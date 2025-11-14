package com.parcial.producto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponseDTO {
    
    private Long idProducto;
    private String nombre;
    private BigDecimal precio;
    private String mensaje;
}
