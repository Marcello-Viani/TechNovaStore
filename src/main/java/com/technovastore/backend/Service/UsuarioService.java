package com.technovastore.backend.Service;

import com.technovastore.backend.Entity.Usuario;
import com.technovastore.backend.Repository.UsuarioRepository;
import com.technovastore.backend.Dto.LoginRequest;
import com.technovastore.backend.Dto.LoginResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtService jwtService;


    public LoginResponse validarLogin(LoginRequest loginRequest) {

        if (loginRequest.getEmail() == null || loginRequest.getEmail().isBlank()) {
            return new LoginResponse("error", "El email es obligatorio");
        }

        if (loginRequest.getPassword() == null || loginRequest.getPassword().isBlank()) {
            return new LoginResponse("error", "La contraseña es obligatoria");
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmailAndPasswordHashed(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        if (usuarioOpt.isEmpty()) {
            return new LoginResponse("error", "Credenciales incorrectas");
        }

        Usuario usuario = usuarioOpt.get();

        String token = jwtService.generarToken(
                usuario.getIdUsuario().longValue(),
                usuario.getEmail(),
                usuario.getRol()
        );

        return new LoginResponse(
                "ok",
                "Login exitoso",
                token,
                usuario.getRol(),
                usuario.getNombre()
        );
    }


    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }


    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }


    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }


    public Usuario crearUsuario(Usuario usuario) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                    "Ya existe un usuario con el email: " + usuario.getEmail()
            );
        }

        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (usuario.getPassword() == null || usuario.getPassword().isBlank()) {
            throw new IllegalArgumentException("La contraseña es obligatoria");
        }

        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("El email es obligatorio");
        }

        if (usuario.getRol() == null || usuario.getRol().isBlank()) {
            usuario.setRol("CLIENTE REGISTRADO");
        }

        return usuarioRepository.save(usuario);
    }


    public Usuario actualizarUsuario(Long id, Usuario datosActualizados) {

        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);

        if (usuarioOpt.isEmpty()) {
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + id);
        }

        Usuario usuario = usuarioOpt.get();

        if (datosActualizados.getNombre() != null) {
            usuario.setNombre(datosActualizados.getNombre());
        }

        if (datosActualizados.getApellidos() != null) {
            usuario.setApellidos(datosActualizados.getApellidos());
        }

        return usuarioRepository.save(usuario);
    }


    public void eliminarUsuario(Integer id) {

        if (!usuarioRepository.existsById(id.longValue())) {
            throw new IllegalArgumentException("Usuario no encontrado con ID: " + id);
        }

        usuarioRepository.deleteById(id.longValue());
    }
}