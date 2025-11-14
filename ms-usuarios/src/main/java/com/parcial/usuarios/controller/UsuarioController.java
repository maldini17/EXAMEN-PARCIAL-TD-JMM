package com.parcial.usuarios.controller;

import com.parcial.usuarios.dto.LoginRequestDTO;
import com.parcial.usuarios.dto.LoginResponseDTO;
import com.parcial.usuarios.entity.Usuario;
import com.parcial.usuarios.service.UsuarioService;
import com.parcial.usuarios.util.ApiRoutes;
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
@RequestMapping(ApiRoutes.USUARIOS_BASE)
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "API para gestión de usuarios y autenticación")
public class UsuarioController {
    
    private final UsuarioService usuarioService;
    
    @Operation(summary = "Login de usuario", description = "Autentica un usuario con nombre y clave")
    @PostMapping(ApiRoutes.LOGIN)
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        log.info("Solicitud de login recibida para usuario: {}", request.getNombre());
        LoginResponseDTO response = usuarioService.login(request);
        
        if (response.isAutenticado()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    @Operation(summary = "Crear usuario", description = "Crea un nuevo usuario en el sistema")
    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(@RequestBody Usuario usuario) {
        log.info("Solicitud de creación de usuario recibida: {}", usuario.getNombre());
        Usuario nuevoUsuario = usuarioService.crearUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }
}
