package com.appointmed.backend.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario saveUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Optional<Usuario> getUsuario(String correo) {
        return usuarioRepository.findById(correo);
    }

    public List<Usuario> getAllPacientes() {
        return usuarioRepository.findAllPacientes();
    }

    public void deleteUsuario(String correo) {
        usuarioRepository.deleteById(correo);
    }
}
