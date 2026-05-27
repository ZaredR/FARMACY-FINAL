package com.farmacy.api.mapper;

import com.farmacy.api.entity.SaleEntity;
import com.farmacy.api.model.Sale;
import com.farmacy.api.model.SaleResponse;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.ZoneOffset;

@ApplicationScoped
public class SaleMapper {

    public SaleEntity toEntity(Sale sale) {
        if (sale == null) return null;

        SaleEntity entity = new SaleEntity();
        entity.saleId        = sale.getSaleId();
        entity.saleDate      = sale.getSaleDate();
        entity.paymentMethod = sale.getPaymentMethod() != null ? sale.getPaymentMethod().getValue() : null;
        entity.type          = sale.getType();
        entity.quantity      = sale.getQuantity();
        entity.employeeId    = sale.getEmployeeId();
        entity.clientId      = sale.getClientId();
        return entity;
    }

    public SaleResponse toResponse(SaleEntity entity) {
        if (entity == null) return null;

        SaleResponse response = new SaleResponse();
        response.setSaleId(entity.saleId);
        response.setSaleDate(entity.saleDate);
        response.setType(entity.type);
        response.setQuantity(entity.quantity);
        response.setEmployeeId(entity.employeeId);
        response.setClientId(entity.clientId);

        if (entity.paymentMethod != null) {
            try {
                response.setPaymentMethod(SaleResponse.PaymentMethodEnum.fromValue(entity.paymentMethod));
            } catch (IllegalArgumentException ignored) {}
        }
        if (entity.createdAt != null) {
            response.setCreatedAt(entity.createdAt.atOffset(ZoneOffset.UTC));
        }
        return response;
    }
}