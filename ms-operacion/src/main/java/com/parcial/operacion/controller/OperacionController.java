package com.parcial.operacion.controller;

import com.parcial.operacion.dto.OperacionResponseDTO;
import com.parcial.operacion.dto.RegistrarOperacionRequestDTO;
import com.parcial.operacion.service.OperacionService;
import com.parcial.operacion.util.ApiRoutes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(ApiRoutes.OPERACIONES_BASE)
@RequiredArgsConstructor
@Tag(name = "Operaciones", description = "API para gestión de operaciones")
public class OperacionController {
    
    private final OperacionService operacionService;
    
    @Operation(summary = "Registrar operación", description = "Registra una nueva operación en el sistema")
    @PostMapping(ApiRoutes.REGISTRAR)
    public ResponseEntity<OperacionResponseDTO> registrarOperacion(
            @Valid @RequestBody RegistrarOperacionRequestDTO request) {
        log.info("Solicitud de registro de operación recibida para cliente ID: {}", 
            request.getIdCliente());
        OperacionResponseDTO response = operacionService.registrarOperacion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
