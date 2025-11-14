package com.parcial.usuarios.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {
    
    @NotBlank(message = "El nombre de usuario es obligatorio")
    private String nombre;
    
    @NotBlank(message = "La clave es obligatoria")
    private String clave;
}
