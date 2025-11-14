-- Script de inicialización para PostgreSQL - Base de datos: db_producto

-- Crear tabla producto si no existe (Spring Boot la crea automáticamente, pero incluimos el script)
CREATE TABLE IF NOT EXISTS producto (
    id_producto BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL
);

-- Insertar productos de prueba
INSERT INTO producto (nombre, precio) VALUES
    ('Laptop Dell XPS 15', 1299.99),
    ('Mouse Logitech MX Master', 99.99),
    ('Teclado Mecánico Corsair', 149.99),
    ('Monitor Samsung 27"', 299.99),
    ('Audífonos Sony WH-1000XM4', 349.99)
ON CONFLICT DO NOTHING;

-- Verificar que los datos fueron insertados
SELECT * FROM producto;

-- Mensaje de confirmación
SELECT 'Base de datos db_producto inicializada correctamente' AS mensaje;
