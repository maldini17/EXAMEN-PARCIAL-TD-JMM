package com.parcial.operacion.util;

public class ApiRoutes {
    
    // Base path
    public static final String API_BASE = "/api";
    public static final String VERSION = "/v1";
    
    // Operaciones paths
    public static final String OPERACIONES = "/operaciones";
    public static final String REGISTRAR = "/registrar";
    
    // Rutas completas
    public static final String OPERACIONES_BASE = API_BASE + VERSION + OPERACIONES;
    public static final String OPERACIONES_REGISTRAR = OPERACIONES_BASE + REGISTRAR;
    
    private ApiRoutes() {
        // Constructor privado para evitar instanciación
    }
}
