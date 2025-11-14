package com.parcial.producto.util;

public class ApiRoutes {
    
    // Base path
    public static final String API_BASE = "/api";
    public static final String VERSION = "/v1";
    
    // Productos paths
    public static final String PRODUCTOS = "/productos";
    public static final String ACTUALIZAR_PRECIO = "/actualizar-precio";
    
    // Rutas completas
    public static final String PRODUCTOS_BASE = API_BASE + VERSION + PRODUCTOS;
    public static final String PRODUCTOS_ACTUALIZAR_PRECIO = PRODUCTOS_BASE + ACTUALIZAR_PRECIO;
    
    private ApiRoutes() {
        // Constructor privado para evitar instanciación
    }
}
