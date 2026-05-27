package com.farmacy.api.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "medications")
public class MedicationEntity extends PanacheEntity {

    @Column(name = "medication_id", unique = true, nullable = false)
    public String medicationId;

    @Column(name = "medication_name", nullable = false)
    public String medicationName;

    @Column(name = "content")
    public BigDecimal content;

    @Column(name = "price")
    public BigDecimal price;

    @Column(name = "expiration_date")
    public LocalDate expirationDate;

    @Column(name = "in_stock")
    public Boolean inStock;

    @Column(name = "created_at", updatable = false)
    public LocalDateTime createdAt;

    @Column(name = "updated_at")
    public LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "MedicationEntity{id=" + id + ", medicationId=" + medicationId + ", name=" + medicationName + ", inStock=" + inStock + "}";
    }
}
