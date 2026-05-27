package com.farmacy.api.mapper;

import com.farmacy.api.entity.MedicationEntity;
import com.farmacy.api.model.Medication;
import com.farmacy.api.model.MedicationResponse;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.ZoneOffset;

@ApplicationScoped
public class MedicationMapper {

    public MedicationEntity toEntity(Medication medication) {
        if (medication == null) return null;

        MedicationEntity entity = new MedicationEntity();
        entity.medicationId   = medication.getMedicationID();
        entity.medicationName = medication.getMedicationName();
        entity.content        = medication.getContent();
        entity.price          = medication.getPrice();
        entity.expirationDate = medication.getExpirationDate();
        entity.inStock        = medication.getInStock();
        return entity;
    }

    public MedicationResponse toResponse(MedicationEntity entity) {
        if (entity == null) return null;

        MedicationResponse response = new MedicationResponse();
        response.setMedicationID(entity.medicationId);
        response.setMedicationName(entity.medicationName);
        response.setContent(entity.content);
        response.setPrice(entity.price);
        response.setExpirationDate(entity.expirationDate);
        response.setInStock(entity.inStock);

        if (entity.createdAt != null) {
            response.setCreatedAt(entity.createdAt.atOffset(ZoneOffset.UTC));
        }
        if (entity.updatedAt != null) {
            response.setUpdatedAt(entity.updatedAt.atOffset(ZoneOffset.UTC));
        }
        return response;
    }
}