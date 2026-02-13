package com.technovastore.backend.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private String status;
    private String mensaje;
    private String token;
    private String rol;
    private String nombre;


    // Constructor para ERROR (sin token)
    public LoginResponse(String status, String mensaje) {
        this.status = status;
        this.mensaje = mensaje;
        this.token = null;
        this.rol = null;
        this.nombre = null;
    }
}