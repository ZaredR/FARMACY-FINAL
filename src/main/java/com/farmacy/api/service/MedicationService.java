package com.farmacy.api.service;

import com.farmacy.api.entity.MedicationEntity;
import com.farmacy.api.mapper.MedicationMapper;
import com.farmacy.api.model.Medication;
import com.farmacy.api.model.MedicationPatch;
import com.farmacy.api.model.MedicationResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
public class MedicationService {

    @Inject
    MedicationMapper medicationMapper;

    @Transactional
    public MedicationResponse createMedication(Medication medicationRequest) {
        System.out.println("Service - Creando medicamento: " + medicationRequest.getMedicationID());

        if (MedicationEntity.find("medicationId", medicationRequest.getMedicationID()).firstResult() != null) {
            return null;
        }

        MedicationEntity entity = medicationMapper.toEntity(medicationRequest);
        entity.persist();

        System.out.println("Service - Medicamento creado con ID: " + entity.id);
        return medicationMapper.toResponse(entity);
    }

    public List<MedicationResponse> getAllMedications(String nombre, Boolean caducados) {
        System.out.println("Service - Obteniendo todos los medicamentos");

        List<MedicationEntity> entities;
        LocalDate today = LocalDate.now();
        String pattern = nombre != null ? "%" + nombre.toLowerCase() + "%" : null;

        if (pattern != null && caducados != null) {
            if (caducados) {
                entities = MedicationEntity.find(
                        "lower(medicationName) like ?1 and expirationDate < ?2", pattern, today).list();
            } else {
                entities = MedicationEntity.find(
                        "lower(medicationName) like ?1 and expirationDate >= ?2", pattern, today).list();
            }
        } else if (pattern != null) {
            entities = MedicationEntity.find("lower(medicationName) like ?1", pattern).list();
        } else if (caducados != null) {
            if (caducados) {
                entities = MedicationEntity.find("expirationDate < ?1", today).list();
            } else {
                entities = MedicationEntity.find("expirationDate >= ?1", today).list();
            }
        } else {
            entities = MedicationEntity.listAll();
        }

        return entities.stream().map(medicationMapper::toResponse).toList();
    }

    public MedicationResponse getMedicationById(String medicationId) {
        System.out.println("Service - Buscando medicamento con ID: " + medicationId);

        MedicationEntity entity = MedicationEntity.find("medicationId", medicationId).firstResult();

        if (entity != null) {
            System.out.println("Service - Medicamento encontrado: " + entity.toString());
            return medicationMapper.toResponse(entity);
        } else {
            System.out.println("Service - Medicamento no encontrado con ID: " + medicationId);
            return null;
        }
    }

    @Transactional
    public MedicationResponse updateMedication(String id, MedicationPatch patchRequest) {
        System.out.println("Service - Actualizando medicamento con ID: " + id);

        MedicationEntity entity = MedicationEntity.find("medicationId", id).firstResult();

        if (entity != null) {
            if (patchRequest.getMedicationName() != null) entity.medicationName = patchRequest.getMedicationName();
            if (patchRequest.getContent()        != null) entity.content        = patchRequest.getContent();
            if (patchRequest.getPrice()          != null) entity.price          = patchRequest.getPrice();
            if (patchRequest.getExpirationDate() != null) entity.expirationDate = patchRequest.getExpirationDate();
            if (patchRequest.getInStock()        != null) entity.inStock        = patchRequest.getInStock();

            System.out.println("Service - Medicamento actualizado: " + entity.toString());
            return medicationMapper.toResponse(entity);
        } else {
            System.out.println("Service - No se puede actualizar. Medicamento no encontrado con ID: " + id);
            return null;
        }
    }

    @Transactional
    public boolean deleteMedication(String id) {
        System.out.println("Service - Eliminando medicamento con ID: " + id);

        long deleted = MedicationEntity.delete("medicationId", id);

        if (deleted > 0) {
            System.out.println("Service - Medicamento eliminado exitosamente");
        } else {
            System.out.println("Service - No se pudo eliminar. Medicamento no encontrado con ID: " + id);
        }
        return deleted > 0;
    }
}
