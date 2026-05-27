package com.farmacy.api.service;

import com.farmacy.api.entity.SaleEntity;
import com.farmacy.api.mapper.SaleMapper;
import com.farmacy.api.model.Sale;
import com.farmacy.api.model.SalePatch;
import com.farmacy.api.model.SaleResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class SaleService {

    @Inject
    SaleMapper saleMapper;

    @Transactional
    public SaleResponse processSale(Sale saleRequest) {
        System.out.println("Service - Creando venta: " + saleRequest.getSaleId());

        if (SaleEntity.find("saleId", saleRequest.getSaleId()).firstResult() != null) {
            return null;
        }

        SaleEntity entity = saleMapper.toEntity(saleRequest);
        entity.persist();

        System.out.println("Service - Venta creada con ID: " + entity.id);
        return saleMapper.toResponse(entity);
    }

    public List<SaleResponse> getAllSales(String empleadoId) {
        System.out.println("Service - Obteniendo todas las ventas");

        List<SaleEntity> entities;
        if (empleadoId != null && !empleadoId.isBlank()) {
            entities = SaleEntity.find("employeeId", empleadoId).list();
        } else {
            entities = SaleEntity.listAll();
        }

        return entities.stream().map(saleMapper::toResponse).toList();
    }

    public SaleResponse getSaleById(String saleId) {
        System.out.println("Service - Buscando venta con ID: " + saleId);

        SaleEntity entity = SaleEntity.find("saleId", saleId).firstResult();

        if (entity != null) {
            System.out.println("Service - Venta encontrada: " + entity.toString());
            return saleMapper.toResponse(entity);
        } else {
            System.out.println("Service - Venta no encontrada con ID: " + saleId);
            return null;
        }
    }

    @Transactional
    public SaleResponse updateSale(String saleId, SalePatch patch) {
        System.out.println("Service - Actualizando venta con ID: " + saleId);

        SaleEntity entity = SaleEntity.find("saleId", saleId).firstResult();

        if (entity != null) {
            if (patch.getPaymentMethod() != null) entity.paymentMethod = patch.getPaymentMethod();
            if (patch.getQuantity()      != null) entity.quantity      = patch.getQuantity();

            System.out.println("Service - Venta actualizada: " + entity.toString());
            return saleMapper.toResponse(entity);
        } else {
            System.out.println("Service - No se puede actualizar. Venta no encontrada con ID: " + saleId);
            return null;
        }
    }

    @Transactional
    public boolean deleteSale(String saleId) {
        System.out.println("Service - Eliminando venta con ID: " + saleId);

        long deleted = SaleEntity.delete("saleId", saleId);

        if (deleted > 0) {
            System.out.println("Service - Venta eliminada exitosamente");
        } else {
            System.out.println("Service - No se pudo eliminar. Venta no encontrada con ID: " + saleId);
        }
        return deleted > 0;
    }
}
