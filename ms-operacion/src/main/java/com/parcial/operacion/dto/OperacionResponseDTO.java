package com.parcial.operacion.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OperacionResponseDTO {
    
    private Long idOperacion;
    private Long idCliente;
    private String tipoOperacion;
    private BigDecimal total;
    private String mensaje;
}
