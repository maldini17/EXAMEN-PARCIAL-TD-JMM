package com.parcial.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDTO {
    
    private String idUsuario;
    private String nombre;
    private boolean autenticado;
    private String mensaje;
}
