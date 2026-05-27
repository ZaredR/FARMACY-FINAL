package com.farmacy.api.service;

import com.farmacy.api.entity.EmployeeEntity;
import com.farmacy.api.mapper.EmployeeMapper;
import com.farmacy.api.model.Employee;
import com.farmacy.api.model.EmployeePatch;
import com.farmacy.api.model.EmployeeResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class EmployeeService {

    @Inject
    EmployeeMapper employeeMapper;

    @Transactional
    public EmployeeResponse createEmployee(Employee employee) {
        System.out.println("Service - Creando empleado: " + employee.getEmployeeID());

        if (EmployeeEntity.find("employeeId", employee.getEmployeeID()).firstResult() != null) {
            return null;
        }

        EmployeeEntity entity = employeeMapper.toEntity(employee);
        entity.persist();

        System.out.println("Service - Empleado creado con ID: " + entity.id);
        return employeeMapper.toResponse(entity);
    }

    public List<EmployeeResponse> getAllEmployees(String nombre) {
        System.out.println("Service - Obteniendo todos los empleados");

        List<EmployeeEntity> entities;
        if (nombre != null && !nombre.isBlank()) {
            entities = EmployeeEntity.find("lower(employeeName) like ?1",
                    "%" + nombre.toLowerCase() + "%").list();
        } else {
            entities = EmployeeEntity.listAll();
        }

        return entities.stream().map(employeeMapper::toResponse).toList();
    }

    public EmployeeResponse getEmployeeById(String id) {
        System.out.println("Service - Buscando empleado con ID: " + id);

        EmployeeEntity entity = EmployeeEntity.find("employeeId", id).firstResult();

        if (entity != null) {
            System.out.println("Service - Empleado encontrado: " + entity.toString());
            return employeeMapper.toResponse(entity);
        } else {
            System.out.println("Service - Empleado no encontrado con ID: " + id);
            return null;
        }
    }

    @Transactional
    public EmployeeResponse updateEmployee(String id, EmployeePatch patch) {
        System.out.println("Service - Actualizando empleado con ID: " + id);

        EmployeeEntity entity = EmployeeEntity.find("employeeId", id).firstResult();

        if (entity != null) {
            if (patch.getEmployeeName() != null) {
                entity.employeeName = patch.getEmployeeName();
            }
            if (patch.getShift() != null) {
                entity.shift = patch.getShift();
            }
            System.out.println("Service - Empleado actualizado: " + entity.toString());
            return employeeMapper.toResponse(entity);
        } else {
            System.out.println("Service - No se puede actualizar. Empleado no encontrado con ID: " + id);
            return null;
        }
    }

    @Transactional
    public boolean deleteEmployee(String id) {
        System.out.println("Service - Eliminando empleado con ID: " + id);

        long deleted = EmployeeEntity.delete("employeeId", id);

        if (deleted > 0) {
            System.out.println("Service - Empleado eliminado exitosamente");
        } else {
            System.out.println("Service - No se pudo eliminar. Empleado no encontrado con ID: " + id);
        }
        return deleted > 0;
    }
}
