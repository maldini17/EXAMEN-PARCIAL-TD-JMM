package com.parcial.producto.service;

import com.parcial.producto.dto.ActualizarPrecioRequestDTO;
import com.parcial.producto.dto.ProductoResponseDTO;
import com.parcial.producto.entity.Producto;
import com.parcial.producto.exception.ProductoException;
import com.parcial.producto.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    
    /**
     * Actualiza el precio de un producto
     * @param request Datos de actualización
     * @return Respuesta con el producto actualizado
     */
    @Transactional
    public ProductoResponseDTO actualizarPrecio(ActualizarPrecioRequestDTO request) {
        try {
            log.info("Actualizando precio del producto ID: {}", request.getIdProducto());
            
            Producto producto = productoRepository.findById(request.getIdProducto())
                .orElseThrow(() -> new ProductoException(
                    "Producto no encontrado con ID: " + request.getIdProducto()));
            
            producto.setPrecio(request.getNuevoPrecio());
            Producto productoActualizado = productoRepository.save(producto);
            
            log.info("Precio actualizado exitosamente para producto: {}", productoActualizado.getNombre());
            
            return new ProductoResponseDTO(
                productoActualizado.getIdProducto(),
                productoActualizado.getNombre(),
                productoActualizado.getPrecio(),
                "Precio actualizado exitosamente"
            );
            
        } catch (ProductoException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error al actualizar precio: {}", e.getMessage(), e);
            throw new ProductoException("Error al actualizar el precio del producto", e);
        }
    }
    
    /**
     * Crea un nuevo producto (método auxiliar para pruebas)
     * @param producto Producto a crear
     * @return Producto creado
     */
    public Producto crearProducto(Producto producto) {
        try {
            log.info("Creando nuevo producto: {}", producto.getNombre());
            
            Producto nuevoProducto = productoRepository.save(producto);
            log.info("Producto creado exitosamente con ID: {}", nuevoProducto.getIdProducto());
            
            return nuevoProducto;
            
        } catch (Exception e) {
            log.error("Error al crear producto: {}", e.getMessage(), e);
            throw new ProductoException("Error al crear producto", e);
        }
    }
}
