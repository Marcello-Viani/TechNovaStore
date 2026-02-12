package com.technovastore.backend.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;  // ← ESTE IMPORT
import java.time.LocalDateTime;

@Entity
@Table(name = "Producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @Column(name = "SKU", length = 10)
    private String sku;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;  // ← CAMBIO AQUÍ

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;

    @Column(name = "imagen", length = 255)
    private String imagen;

    @Column(name = "activo")
    private Boolean activo = true;

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @PrePersist
    protected void onCreate() {
        if (fechaCreacion == null) {
            fechaCreacion = LocalDateTime.now();
        }
        if (activo == null) {
            activo = true;
        }
    }
}