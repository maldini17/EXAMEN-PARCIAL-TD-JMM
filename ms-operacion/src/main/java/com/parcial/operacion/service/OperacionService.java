package com.parcial.operacion.service;

import com.parcial.operacion.dto.OperacionResponseDTO;
import com.parcial.operacion.dto.RegistrarOperacionRequestDTO;
import com.parcial.operacion.entity.Operacion;
import com.parcial.operacion.exception.OperacionException;
import com.parcial.operacion.repository.OperacionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OperacionService {
    
    private final OperacionRepository operacionRepository;
    
    /**
     * Registra una nueva operación
     * @param request Datos de la operación
     * @return Respuesta con la operación registrada
     */
    @Transactional
    public OperacionResponseDTO registrarOperacion(RegistrarOperacionRequestDTO request) {
        try {
            log.info("Registrando nueva operación para cliente ID: {}", request.getIdCliente());
            
            Operacion operacion = new Operacion();
            operacion.setIdCliente(request.getIdCliente());
            operacion.setTipoOperacion(request.getTipoOperacion());
            operacion.setTotal(request.getTotal());
            
            Operacion operacionGuardada = operacionRepository.save(operacion);
            
            log.info("Operación registrada exitosamente con ID: {}", operacionGuardada.getIdOperacion());
            
            return new OperacionResponseDTO(
                operacionGuardada.getIdOperacion(),
                operacionGuardada.getIdCliente(),
                operacionGuardada.getTipoOperacion(),
                operacionGuardada.getTotal(),
                "Operación registrada exitosamente"
            );
            
        } catch (Exception e) {
            log.error("Error al registrar operación: {}", e.getMessage(), e);
            throw new OperacionException("Error al registrar la operación", e);
        }
    }
}
