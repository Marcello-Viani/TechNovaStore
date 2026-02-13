package com.technovastore.backend.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    // Clave secreta
    private static final String SECRET_KEY = "TechNovaSecretKeyParaJWT2025MuySegura123456789";

    // Tiempo de expiración: 24 horas
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;


    /**
     * Genera un token JWT para un usuario
     */
    public String generarToken(Long idUsuario, String email, String rol) {

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", idUsuario);
        claims.put("email", email);
        claims.put("rol", rol);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }


    /**
     * Valida si un token es válido
     */
    public boolean validarToken(String token) {
        try {
            Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }


    /**
     * Extrae todos los claims del token
     */
    private Claims extraerClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }


    /**
     * Extrae el ID del usuario del token
     */
    public Long extraerIdUsuario(String token) {
        Claims claims = extraerClaims(token);
        return Long.valueOf(claims.get("id").toString());
    }


    /**
     * Extrae el email del usuario del token
     */
    public String extraerEmail(String token) {
        return extraerClaims(token).getSubject();
    }


    /**
     * Extrae el rol del usuario del token
     */
    public String extraerRol(String token) {
        Claims claims = extraerClaims(token);
        return claims.get("rol").toString();
    }


    /**
     * Verifica si el token ha expirado
     */
    public boolean tokenExpirado(String token) {
        Date fechaExpiracion = extraerClaims(token).getExpiration();
        return fechaExpiracion.before(new Date());
    }
}