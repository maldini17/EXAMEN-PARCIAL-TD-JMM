package com.parcial.usuarios.service;

import com.parcial.usuarios.dto.LoginRequestDTO;
import com.parcial.usuarios.dto.LoginResponseDTO;
import com.parcial.usuarios.entity.Usuario;
import com.parcial.usuarios.exception.UsuarioException;
import com.parcial.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;
    
    /**
     * Autentica un usuario con nombre y clave
     * @param request Datos de login
     * @return Respuesta con resultado de autenticación
     */
    public LoginResponseDTO login(LoginRequestDTO request) {
        try {
            log.info("Intentando autenticar usuario: {}", request.getNombre());
            
            Optional<Usuario> usuarioOpt = usuarioRepository
                .findByNombreAndClave(request.getNombre(), request.getClave());
            
            if (usuarioOpt.isPresent()) {
                Usuario usuario = usuarioOpt.get();
                log.info("Usuario autenticado correctamente: {}", usuario.getNombre());
                
                return new LoginResponseDTO(
                    usuario.getIdUsuario(),
                    usuario.getNombre(),
                    true,
                    "Login exitoso"
                );
            } else {
                log.warn("Credenciales inválidas para usuario: {}", request.getNombre());
                
                return new LoginResponseDTO(
                    null,
                    request.getNombre(),
                    false,
                    "Credenciales inválidas"
                );
            }
            
        } catch (Exception e) {
            log.error("Error durante el login: {}", e.getMessage(), e);
            throw new UsuarioException("Error al procesar el login", e);
        }
    }
    
    /**
     * Crea un nuevo usuario (método auxiliar para pruebas)
     * @param usuario Usuario a crear
     * @return Usuario creado
     */
    public Usuario crearUsuario(Usuario usuario) {
        try {
            log.info("Creando nuevo usuario: {}", usuario.getNombre());
            
            // Verificar si el usuario ya existe
            Optional<Usuario> existente = usuarioRepository.findByNombre(usuario.getNombre());
            if (existente.isPresent()) {
                throw new UsuarioException("El usuario ya existe");
            }
            
            Usuario nuevoUsuario = usuarioRepository.save(usuario);
            log.info("Usuario creado exitosamente con ID: {}", nuevoUsuario.getIdUsuario());
            
            return nuevoUsuario;
            
        } catch (Exception e) {
            log.error("Error al crear usuario: {}", e.getMessage(), e);
            throw new UsuarioException("Error al crear usuario", e);
        }
    }
}
