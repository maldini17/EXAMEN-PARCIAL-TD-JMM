-- Script de inicialización para MySQL - Base de datos: db_operacion

-- Usar la base de datos
USE db_operacion;

-- Crear tabla operacion si no existe (Spring Boot la crea automáticamente, pero incluimos el script)
CREATE TABLE IF NOT EXISTS operacion (
    id_operacion BIGINT PRIMARY KEY AUTO_INCREMENT,
    id_cliente BIGINT NOT NULL,
    tipo_operacion VARCHAR(50) NOT NULL,
    total DECIMAL(10,2) NOT NULL
);

-- Insertar operaciones de prueba
INSERT INTO operacion (id_cliente, tipo_operacion, total) VALUES
    (1, 'COMPRA', 1500.00),
    (2, 'VENTA', 800.50),
    (1, 'COMPRA', 2300.75),
    (3, 'TRANSFERENCIA', 500.00),
    (2, 'COMPRA', 1200.25);

-- Verificar que los datos fueron insertados
SELECT * FROM operacion;

-- Mensaje de confirmación
SELECT 'Base de datos db_operacion inicializada correctamente' AS mensaje;
