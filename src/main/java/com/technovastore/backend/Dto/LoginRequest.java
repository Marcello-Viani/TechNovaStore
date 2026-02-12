package com.technovastore.backend.Dto;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO PARA PETICIÓN DE LOGIN
 *
 * Este objeto representa los datos que el cliente envía al hacer login
 *
 * JSON de ejemplo:
 * {
 *   "email": "admin@technova.com",
 *   "password": "admin123"
 * }
 */
@Data  // ← Genera getters, setters, toString, etc.
@NoArgsConstructor  // ← Constructor vacío
@AllArgsConstructor  // ← Constructor con todos los parámetros
public class LoginRequest {

    /**
     * Email del usuario
     *
     * @Email → Valida que tenga formato de email válido
     * @NotBlank → No puede estar vacío ni ser solo espacios
     */
    @Email(message = "El email debe tener un formato válido")
    @NotBlank(message = "El email es obligatorio")
    private String email;

    // EXPLICACIÓN DE @Email:
    // - Valida que el string tenga formato: algo@algo.com
    // - "admin@" → NO válido
    // - "admin.com" → NO válido
    // - "admin@technova.com" → Válido
    //
    // El mensaje personalizado se mostrará si la validación falla


    /**
     * Contraseña del usuario
     */
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    // NOTA DE SEGURIDAD:
    // En producción NUNCA almacenes contraseñas en texto plano
    // Usa BCrypt para encriptar:
    // BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    // String hashedPassword = encoder.encode("admin123");
}
