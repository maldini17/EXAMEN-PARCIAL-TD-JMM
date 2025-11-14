package com.parcial.usuarios.util;

public class ApiRoutes {
    
    // Base path
    public static final String API_BASE = "/api";
    public static final String VERSION = "/v1";
    
    // Usuarios paths
    public static final String USUARIOS = "/usuarios";
    public static final String LOGIN = "/login";
    
    // Rutas completas
    public static final String USUARIOS_BASE = API_BASE + VERSION + USUARIOS;
    public static final String USUARIOS_LOGIN = USUARIOS_BASE + LOGIN;
    
    private ApiRoutes() {
        // Constructor privado para evitar instanciación
    }
}
