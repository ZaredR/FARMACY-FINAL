package com.farmacy.api.mapper;

import com.farmacy.api.entity.EmployeeEntity;
import com.farmacy.api.model.Employee;
import com.farmacy.api.model.EmployeeResponse;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.ZoneOffset;

@ApplicationScoped
public class EmployeeMapper {

    public EmployeeEntity toEntity(Employee employee) {
        if (employee == null) return null;

        EmployeeEntity entity = new EmployeeEntity();
        entity.employeeId   = employee.getEmployeeID();
        entity.employeeName = employee.getEmployeeName();
        entity.position     = employee.getPosition() != null ? employee.getPosition().getValue() : null;
        entity.shift        = employee.getShift()    != null ? employee.getShift().getValue()    : null;
        entity.phone        = employee.getPhone();
        entity.hireDate     = employee.getHireDate();
        return entity;
    }

    public EmployeeResponse toResponse(EmployeeEntity entity) {
        if (entity == null) return null;

        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeID(entity.employeeId);
        response.setEmployeeName(entity.employeeName);

        if (entity.position != null) {
            try {
                response.setPosition(EmployeeResponse.PositionEnum.fromValue(entity.position));
            } catch (IllegalArgumentException ignored) {}
        }
        if (entity.shift != null) {
            try {
                response.setShift(EmployeeResponse.ShiftEnum.fromValue(entity.shift));
            } catch (IllegalArgumentException ignored) {}
        }

        response.setPhone(entity.phone);
        response.setHireDate(entity.hireDate);
        if (entity.createdAt != null) {
            response.setCreatedAt(entity.createdAt.atOffset(ZoneOffset.UTC));
        }
        return response;
    }
}