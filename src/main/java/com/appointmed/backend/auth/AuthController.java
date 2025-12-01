package com.appointmed.backend.auth;

import com.appointmed.backend.user.Usuario;
import com.appointmed.backend.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String correo = credentials.get("correo");
        String password = credentials.get("password");

        Optional<Usuario> userOpt = userService.getUsuario(correo);
        if (userOpt.isPresent()) {
            Usuario user = userOpt.get();
            if (user.getPassword().equals(password)) {
                // In a real app, generate JWT here
                return ResponseEntity.ok(user);
            }
        }
        return ResponseEntity.status(401).body("Credenciales incorrectas");
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Usuario usuario) {
        if (userService.getUsuario(usuario.getCorreo()).isPresent()) {
            return ResponseEntity.badRequest().body("Correo ya existe");
        }
        return ResponseEntity.ok(userService.saveUsuario(usuario));
    }
}
