package com.technovastore.backend.Service;

import com.technovastore.backend.Entity.Usuario;
import com.technovastore.backend.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // =======================================
    // MÉTODO 1: LISTAR TODOS LOS USUARIOS
    // =======================================
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // =======================================
    // MÉTODO 2: BUSCAR USUARIO POR ID
    // =======================================
    public Optional<Usuario> buscarPorId(Integer id) {  // ← CAMBIO: Long → Integer
        return usuarioRepository.findById(id);
    }

    // =======================================
    // MÉTODO 3: CREAR USUARIO
    // =======================================
    public Usuario crearUsuario(Usuario usuario) {
        // Validar que el email no exista
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }
        return usuarioRepository.save(usuario);
    }

    // =======================================
    // MÉTODO 4: BUSCAR USUARIO POR EMAIL
    // =======================================
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    // =======================================
    // MÉTODO 5: ACTUALIZAR PERFIL DE USUARIO
    // =======================================
    /**
     * Actualiza los datos de un usuario
     * @param id ID del usuario
     * @param datosActualizados Nuevos datos
     * @return Usuario actualizado
     */
    public Usuario actualizarUsuario(Integer id, Usuario datosActualizados) {  // ← CAMBIO: Long → Integer
        // Buscar el usuario existente
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);

        if (usuarioOpt.isEmpty()) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }

        Usuario usuario = usuarioOpt.get();

        // Actualizar campos (solo si no son null)
        if (datosActualizados.getNombre() != null) {
            usuario.setNombre(datosActualizados.getNombre());
        }

        if (datosActualizados.getEmail() != null && !datosActualizados.getEmail().equals(usuario.getEmail())) {
            // Validar que el nuevo email no exista
            if (usuarioRepository.existsByEmail(datosActualizados.getEmail())) {
                throw new IllegalArgumentException("El email ya está registrado");
            }
            usuario.setEmail(datosActualizados.getEmail());
        }
        if (datosActualizados.getPassword() != null) {
            usuario.setPassword(datosActualizados.getPassword());
        }
        if (datosActualizados.getRol() != null) {
            usuario.setRol(datosActualizados.getRol());
        }

        return usuarioRepository.save(usuario);
    }

    // =======================================
    // MÉTODO 6: ELIMINAR USUARIO
    // =======================================
    public void eliminarUsuario(Integer id) {  // ← CAMBIO: Long → Integer
        if (!usuarioRepository.existsById(id)) {
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    // =======================================
    // MÉTODO 7: VERIFICAR CREDENCIALES (LOGIN)
    // =======================================
    public Optional<Usuario> verificarCredenciales(String email, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);

        if (usuarioOpt.isPresent() && usuarioOpt.get().getPassword().equals(password)) {
            return usuarioOpt;
        }

        return Optional.empty();
    }
}