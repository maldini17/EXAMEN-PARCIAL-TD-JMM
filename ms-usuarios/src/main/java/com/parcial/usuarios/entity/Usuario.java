package com.parcial.usuarios.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "usuario")
public class Usuario {
    
    @Id
    private String idUsuario;
    
    private String nombre;
    
    private String clave;
}
