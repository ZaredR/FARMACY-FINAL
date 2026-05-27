package com.farmacy.api.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "sales")
public class SaleEntity extends PanacheEntity {

    @Column(name = "sale_id", unique = true, nullable = false)
    public String saleId;

    @Column(name = "sale_date", nullable = false)
    public LocalDate saleDate;

    @Column(name = "payment_method", nullable = false)
    public String paymentMethod;

    @Column(name = "type")
    public String type;

    @Column(name = "quantity", nullable = false)
    public Integer quantity;

    @Column(name = "employee_id", nullable = false)
    public String employeeId;

    @Column(name = "client_id")
    public String clientId;

    @Column(name = "created_at", updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "SaleEntity{id=" + id + ", saleId=" + saleId + ", employeeId=" + employeeId + ", quantity=" + quantity + "}";
    }
}
