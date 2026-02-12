package com.technovastore.backend.Controller;

import com.technovastore.backend.Entity.Pedido;
import com.technovastore.backend.Service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // GET /api/pedidos - Listar todos
    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoService.listarPedidos();
    }

    // GET /api/pedidos/usuario/{idUsuario}
    @GetMapping("/usuario/{idUsuario}")
    public List<Pedido> listarPorUsuario(@PathVariable Integer idUsuario) {  // ← CAMBIO: Long → Integer
        return pedidoService.listarPedidosDelUsuario(idUsuario);
    }

    // GET /api/pedidos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {  // ← Long para id_pedido
        return pedidoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/pedidos/{id}/estado
    @PutMapping("/{id}/estado")
    public Pedido cambiarEstado(
            @PathVariable Long id,  // ← Long para id_pedido
            @RequestParam String nuevoEstado) {
        return pedidoService.cambiarEstado(id, nuevoEstado);
    }

    // POST /api/pedidos
    @PostMapping
    public Pedido crearPedido(@RequestBody Pedido pedido) {
        return pedidoService.crearPedido(pedido);
    }

    // DELETE /api/pedidos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {  // ← Long para id_pedido
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/pedidos/buscar
    @GetMapping("/buscar")
    public List<Pedido> buscarConFiltros(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaIni,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFin) {
        return pedidoService.buscarConFiltros(estado, fechaIni, fechaFin);
    }
}