package com.technovastore.backend.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

// Clave primaria compuesta
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
class LineaPedidoId implements Serializable {

    @Column(name = "id_pedido", columnDefinition = "INT UNSIGNED")
    private Integer idPedido;  // ← INT UNSIGNED

    @Column(name = "SKU", length = 10)
    private String sku;  // ← CHAR(10)

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LineaPedidoId that = (LineaPedidoId) o;
        return Objects.equals(idPedido, that.idPedido) &&
                Objects.equals(sku, that.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPedido, sku);
    }
}

@Entity
@Table(name = "Lineas_pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LineaPedido {

    @EmbeddedId
    private LineaPedidoId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("idPedido")
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("sku")
    @JoinColumn(name = "SKU")
    private Producto producto;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @Column(name = "precio_unitario_momento", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitarioMomento;
}