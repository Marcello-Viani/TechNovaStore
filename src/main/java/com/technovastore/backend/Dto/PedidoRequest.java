package com.technovastore.backend.Dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

/**
 * DTO PARA CREAR UN PEDIDO
 *
 * JSON de ejemplo:
 * {
 *   "idUsuario": 1,
 *   "direccionEnvio": "Calle Principal 123, Madrid",
 *   "total": 599.98,
 *   "items": [
 *     {
 *       "idProducto": 1,
 *       "cantidad": 2,
 *       "precioUnitario": 299.99
 *     },
 *     {
 *       "idProducto": 3,
 *       "cantidad": 1,
 *       "precioUnitario": 89.99
 *     }
 *   ]
 * }
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequest {

    @NotNull(message = "El ID de usuario es obligatorio")
    private Long idUsuario;

    @NotNull(message = "La dirección de envío es obligatoria")
    private String direccionEnvio;

    @NotNull(message = "El total es obligatorio")
    @Positive(message = "El total debe ser mayor a 0")
    private Double total;

    @NotEmpty(message = "El pedido debe tener al menos un producto")
    private List<ItemPedidoDTO> items;


    /**
     * CLASE INTERNA: Representa cada línea del pedido
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ItemPedidoDTO {

        @NotNull(message = "El ID del producto es obligatorio")
        private Long idProducto;

        @NotNull(message = "La cantidad es obligatoria")
        @Positive(message = "La cantidad debe ser mayor a 0")
        private Integer cantidad;

        @NotNull(message = "El precio unitario es obligatorio")
        @Positive(message = "El precio debe ser mayor a 0")
        private Double precioUnitario;
    }
}
