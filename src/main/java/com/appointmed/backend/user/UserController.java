package com.appointmed.backend.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{correo}")
    public ResponseEntity<Usuario> getUsuario(@PathVariable String correo) {
        return userService.getUsuario(correo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Usuario> createUsuario(@RequestBody Usuario usuario) {
        return ResponseEntity.ok(userService.saveUsuario(usuario));
    }

    @PutMapping("/{correo}")
    public ResponseEntity<Usuario> updateUsuario(@PathVariable String correo, @RequestBody Usuario usuario) {
        usuario.setCorreo(correo); // Ensure ID matches
        return ResponseEntity.ok(userService.saveUsuario(usuario));
    }

    @DeleteMapping("/{correo}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable String correo) {
        userService.deleteUsuario(correo);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/pacientes")
    public ResponseEntity<List<Usuario>> getAllPacientes() {
        return ResponseEntity.ok(userService.getAllPacientes());
    }
}
