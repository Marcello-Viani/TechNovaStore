package com.technovastore.backend.Service;

import com.technovastore.backend.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * ═══════════════════════════════════════════════════════════
 *  SERVICIO JWT
 * ═══════════════════════════════════════════════════════════
 *
 * Capa de servicio que usa JwtUtil
 *
 * ¿Por qué separar JwtUtil y JwtService?
 * - JwtUtil: Operaciones técnicas de bajo nivel (crear, parsear tokens)
 * - JwtService: Lógica de negocio relacionada con JWT
 *
 * Es una buena práctica de arquitectura de software
 */
@Service
public class JwtService {

    @Autowired
    private JwtUtil jwtUtil;


    /**
     * Genera un token para un usuario
     */
    public String generarToken(Long idUsuario, String email, String rol) {
        return jwtUtil.generarToken(idUsuario, email, rol);
    }


    /**
     * Valida un token completo (estructura + firma + expiración)
     */
    public boolean validarToken(String token) {
        return jwtUtil.validarToken(token);
    }


    /**
     * Extrae el rol del token
     * Útil para verificar permisos
     */
    public String extraerRol(String token) {
        return jwtUtil.extraerRol(token);
    }


    /**
     * Extrae el ID del usuario del token
     * Útil para saber quién está haciendo la petición
     */
    public Long extraerIdUsuario(String token) {
        return jwtUtil.extraerIdUsuario(token);
    }


    /**
     * Extrae el email del token
     */
    public String extraerEmail(String token) {
        return jwtUtil.extraerEmail(token);
    }
}