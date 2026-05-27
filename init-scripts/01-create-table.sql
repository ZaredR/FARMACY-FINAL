-- =====================================
-- FARMACY ITQ - Database Schema
-- =====================================

USE farmacia_itq;

-- =====================================
-- TABLE: Medications
-- =====================================

CREATE TABLE medications (
    id              BIGINT       AUTO_INCREMENT PRIMARY KEY,
    medication_id   VARCHAR(20)  UNIQUE NOT NULL,
    medication_name VARCHAR(150) NOT NULL,
    content         DECIMAL(10,2),
    price           DECIMAL(10,2),
    expiration_date DATE,
    in_stock        BOOLEAN      DEFAULT TRUE,
    created_at      TIMESTAMP    DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- =====================================
-- TABLE: Employees
-- =====================================

CREATE TABLE employees (
    id            BIGINT       AUTO_INCREMENT PRIMARY KEY,
    employee_id   VARCHAR(20)  UNIQUE NOT NULL,
    employee_name VARCHAR(150) NOT NULL,
    position      VARCHAR(20)  NOT NULL,
    shift         VARCHAR(20)  NOT NULL,
    phone         VARCHAR(20),
    hire_date     DATE,
    created_at    TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

-- =====================================
-- TABLE: Clients
-- =====================================

CREATE TABLE clients (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    client_id   VARCHAR(20)  UNIQUE NOT NULL,
    client_name VARCHAR(150) NOT NULL,
    phone       VARCHAR(20),
    email       VARCHAR(150),
    created_at  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

-- =====================================
-- TABLE: Sales
-- =====================================

CREATE TABLE sales (
    id             BIGINT      AUTO_INCREMENT PRIMARY KEY,
    sale_id        VARCHAR(20) UNIQUE NOT NULL,
    sale_date      DATE        NOT NULL,
    payment_method VARCHAR(20) NOT NULL,
    type           VARCHAR(50),
    quantity       INT         NOT NULL,
    employee_id    VARCHAR(20) NOT NULL,
    client_id      VARCHAR(20),
    created_at     TIMESTAMP   DEFAULT CURRENT_TIMESTAMP
);

-- =====================================
-- Tablas de secuencias requeridas por Hibernate para generación de IDs
-- =====================================

CREATE TABLE medications_SEQ (
    next_val BIGINT
) ENGINE=InnoDB;

INSERT INTO medications_SEQ (next_val) VALUES (3);

CREATE TABLE employees_SEQ (
    next_val BIGINT
) ENGINE=InnoDB;

INSERT INTO employees_SEQ (next_val) VALUES (3);

CREATE TABLE sales_SEQ (
    next_val BIGINT
) ENGINE=InnoDB;

INSERT INTO sales_SEQ (next_val) VALUES (2);

-- =====================================
-- INDEXES
-- =====================================

CREATE INDEX idx_medication_name ON medications(medication_name);
CREATE INDEX idx_employee_name   ON employees(employee_name);
CREATE INDEX idx_sale_date       ON sales(sale_date);
CREATE INDEX idx_payment_method  ON sales(payment_method);


-- =====================================
-- SEED DATA
-- =====================================

INSERT INTO medications (medication_id, medication_name, content, price, expiration_date, in_stock) VALUES
('med-001', 'Paracetamol', 500.00, 120.00, '2027-12-31', TRUE),
('med-002', 'Ibuprofeno',  400.00,  95.50, '2027-08-15', TRUE);

INSERT INTO employees (employee_id, employee_name, position, shift, phone, hire_date) VALUES
('emp-001', 'Juan Perez',  'farmaceutico', 'matutino',   '4421234567', '2024-01-10'),
('emp-002', 'Maria Lopez', 'cajero',       'vespertino', '4427654321', '2024-03-12');

INSERT INTO clients (client_id, client_name, phone, email) VALUES
('cli-001', 'Carlos Ramirez', '4421112233', 'carlos@email.com');

INSERT INTO sales (sale_id, sale_date, payment_method, type, quantity, employee_id, client_id) VALUES
('sale-001', '2026-05-14', 'efectivo', 'mostrador', 2, 'emp-001', 'cli-001');
