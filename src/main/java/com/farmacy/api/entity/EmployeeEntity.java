package com.farmacy.api.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
public class EmployeeEntity extends PanacheEntity {

    @Column(name = "employee_id", unique = true, nullable = false)
    public String employeeId;

    @Column(name = "employee_name", nullable = false)
    public String employeeName;

    @Column(name = "position", nullable = false)
    public String position;

    @Column(name = "shift", nullable = false)
    public String shift;

    @Column(name = "phone")
    public String phone;

    @Column(name = "hire_date")
    public LocalDate hireDate;

    @Column(name = "created_at", updatable = false)
    public LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "EmployeeEntity{id=" + id + ", employeeId=" + employeeId + ", name=" + employeeName + ", position=" + position + "}";
    }
}
