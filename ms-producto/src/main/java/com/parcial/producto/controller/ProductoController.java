package com.parcial.producto.controller;

import com.parcial.producto.dto.ActualizarPrecioRequestDTO;
import com.parcial.producto.dto.ProductoResponseDTO;
import com.parcial.producto.entity.Producto;
import com.parcial.producto.service.ProductoService;
import com.parcial.producto.util.ApiRoutes;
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
@RequestMapping(ApiRoutes.PRODUCTOS_BASE)
@RequiredArgsConstructor
@Tag(name = "Productos", description = "API para gestión de productos")
public class ProductoController {
    
    private final ProductoService productoService;
    
    @Operation(summary = "Actualizar precio", description = "Actualiza el precio de un producto existente")
    @PutMapping(ApiRoutes.ACTUALIZAR_PRECIO)
    public ResponseEntity<ProductoResponseDTO> actualizarPrecio(
            @Valid @RequestBody ActualizarPrecioRequestDTO request) {
        log.info("Solicitud de actualización de precio recibida para producto ID: {}", 
            request.getIdProducto());
        ProductoResponseDTO response = productoService.actualizarPrecio(request);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Crear producto", description = "Crea un nuevo producto en el sistema")
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        log.info("Solicitud de creación de producto recibida: {}", producto.getNombre());
        Producto nuevoProducto = productoService.crearProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }
}
