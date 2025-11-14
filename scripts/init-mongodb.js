// Script de inicialización para MongoDB - Base de datos: db_usuario
// Este script debe ejecutarse en MongoDB después de levantar el contenedor

// Cambiar a la base de datos db_usuario
use db_usuario;

// Crear colección usuario si no existe
db.createCollection("usuario");

// Insertar usuarios de prueba
db.usuario.insertMany([
    {
        nombre: "admin",
        clave: "admin123"
    },
    {
        nombre: "usuario1",
        clave: "pass123"
    },
    {
        nombre: "test",
        clave: "test123"
    }
]);

// Crear índice único para el campo nombre
db.usuario.createIndex({ "nombre": 1 }, { unique: true });

// Verificar que los documentos fueron insertados
db.usuario.find().pretty();

print("Base de datos db_usuario inicializada correctamente");
