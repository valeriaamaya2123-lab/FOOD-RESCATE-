package com.sena.controllabs.controller;

public class AuthController {
    
import com.sena.controllabs.entity.Usuario;
import com.sena.controllabs.entity.Rol;
import com.sena.controllabs.repository.UsuarioRepository;
import com.sena.controllabs.repository.RolRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    public AuthController(
            UsuarioRepository usuarioRepository,
            RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(
            @RequestBody Usuario usuario) {

        if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
            return ResponseEntity.badRequest()
                    .body("El correo ya está registrado");
        }

        return ResponseEntity.ok(
                usuarioRepository.save(usuario)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> iniciarSesion(
            @RequestBody Map<String, String> datos) {

        String correo = datos.get("correo");
        String contrasena = datos.get("contrasena");

        return usuarioRepository.findByCorreo(correo)
                .filter(u -> u.getContrasena().equals(contrasena))
                .<ResponseEntity<?>>map(u ->
                        ResponseEntity.ok(Map.of(
                                "mensaje", "Inicio de sesión exitoso",
                                "id", u.getIdUsuario(),
                                "nombre", u.getNombre(),
                                "rol", u.getRol().getNombreRol()
                        )))
                .orElseGet(() -> ResponseEntity
                        .status(401)
                        .body("Correo o contraseña incorrectos"));
    }
}

}
