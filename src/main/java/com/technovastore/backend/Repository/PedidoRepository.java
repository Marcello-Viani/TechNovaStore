package com.technovastore.backend.Repository;

import com.technovastore.backend.Entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    /**
     * Listar pedidos de un usuario
     */
    List<Pedido> findByUsuarioIdUsuario(Integer idUsuario);

    /**
     * Listar pedidos por estado
     */
    List<Pedido> findByEstado(String estado);

    /**
     * Listar pedidos por rango de fechas y estado
     */
    @Query("SELECT p FROM Pedido p WHERE " +
            "(:estado IS NULL OR p.estado = :estado) AND " +
            "(:fechaIni IS NULL OR p.fechaCreacion >= :fechaIni) AND " +  // ← CAMBIO: fechaPedido → fechaCreacion
            "(:fechaFin IS NULL OR p.fechaCreacion <= :fechaFin)")         // ← CAMBIO: fechaPedido → fechaCreacion
    List<Pedido> buscarConFiltros(
            @Param("estado") String estado,
            @Param("fechaIni") LocalDateTime fechaInicio,
            @Param("fechaFin") LocalDateTime fechaFin
    );
}