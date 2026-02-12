package com.technovastore.backend.Service;

import com.technovastore.backend.Entity.Pedido;
import com.technovastore.backend.Repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    // =======================================
    // MÉTODO 2: LISTAR TODOS LOS PEDIDOS
    // =======================================
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    // =======================================
    // MÉTODO 3: LISTAR PEDIDOS DE UN USUARIO
    // =======================================
    public List<Pedido> listarPedidosDelUsuario(Integer idUsuario) {  // ← CAMBIO: Long → Integer
        return pedidoRepository.findByUsuarioIdUsuario(idUsuario);
    }

    // =======================================
    // MÉTODO 4: BUSCAR PEDIDO POR ID
    // =======================================
    public Optional<Pedido> buscarPorId(Long id) {  // ← ESTO QUEDA COMO Long (id_pedido es INT UNSIGNED)
        return pedidoRepository.findById(id);
    }

    // =======================================
    // MÉTODO 5: CAMBIAR ESTADO DEL PEDIDO
    // =======================================
    /**
     * Actualiza el estado de un pedido
     * Estados válidos: "Pendiente", "Procesando", "Enviado", "Entregado", "Cancelado"
     */
    public Pedido cambiarEstado(Long idPedido, String nuevoEstado) {  // ← Long para id_pedido
        Pedido pedido = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }

    // =======================================
    // MÉTODO 6: BUSCAR PEDIDOS CON FILTROS
    // =======================================
    public List<Pedido> buscarConFiltros(String estado, LocalDateTime fechaIni, LocalDateTime fechaFin) {
        return pedidoRepository.buscarConFiltros(estado, fechaIni, fechaFin);
    }

    // =======================================
    // MÉTODO 7: CREAR PEDIDO
    // =======================================
    public Pedido crearPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // =======================================
    // MÉTODO 8: ELIMINAR PEDIDO
    // =======================================
    public void eliminarPedido(Long idPedido) {  // ← Long para id_pedido
        pedidoRepository.deleteById(idPedido);
    }
}