package com.technovastore.backend.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO PARA RESPUESTA DE LOGIN
 *
 * Este objeto representa la respuesta que devuelve el servidor tras un login
 *
 * JSON de ejemplo (exitoso):
 * {
 *   "status": "ok",
 *   "mensaje": "Login exitoso",
 *   "rol": "admin",
 *   "nombre": "Administrador"
 * }
 *
 * JSON de ejemplo (fallido):
 * {
 *   "status": "error",
 *   "mensaje": "Credenciales incorrectas"
 * }
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private String status;   // "ok" o "error"
    private String mensaje;  // Mensaje descriptivo
    private String rol;      // Rol del usuario (admin, cliente, etc.)
    private String nombre;   // Nombre del usuario

    // CONSTRUCTOR PARA RESPUESTA DE ERROR (solo status y mensaje)
    public LoginResponse(String status, String mensaje) {
        this.status = status;
        this.mensaje = mensaje;
    }
}
