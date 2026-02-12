package com.technovastore.backend.Controller;

// ========================================
// IMPORTS NECESARIOS
// ========================================

// Entidades y servicios propios
import com.technovastore.backend.Entity.Producto;
import com.technovastore.backend.Service.ProductoService;

// Anotaciones de Spring Web
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Java estándar
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * ═══════════════════════════════════════════════════════════
 *  CONTROLADOR DE PRODUCTOS
 * ═══════════════════════════════════════════════════════════
 * Este controlador maneja todas las peticiones HTTP relacionadas
 * con productos:
 * - GET    /api/productos               → Listar todos los productos
 * - GET    /api/productos/{sku}         → Obtener un producto específico
 * - GET    /api/productos/categoria/{categoria} → Filtrar por categoría
 * - GET    /api/productos/buscar?termino=x → Buscar por nombre
 * - POST   /api/productos               → Crear un producto nuevo
 * - PUT    /api/productos/{sku}         → Actualizar un producto
 * - DELETE /api/productos/{sku}         → Eliminar un producto
 */
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 1: LISTAR TODOS LOS PRODUCTOS
    // ════════════════════════════════════════════════════════════════

    /**
     * GET /api/productos
     *
     * Devuelve la lista completa de productos activos
     *
     * Ejemplo de petición:
     *   GET http://localhost:7000/api/productos
     *
     * Respuesta JSON:
     * [
     *   {
     *     "sku": "10972379",
     *     "nombre": "Play Station",
     *     "precio": 569.00,
     *     "stock": 5,
     *     "categoria": "Tecnología"
     *   },
     *   ...
     * ]
     */
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> productos = productoService.listarProductos();
        return ResponseEntity.ok(productos);
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 2: OBTENER PRODUCTO POR SKU
    // ════════════════════════════════════════════════════════════════

    /**
     * GET /api/productos/{sku}
     *
     * Obtiene un producto específico por su SKU
     *
     * Ejemplo de petición:
     *   GET http://localhost:7000/api/productos/10972379
     *
     * Respuesta exitosa (200):
     * {
     *   "sku": "10972379",
     *   "nombre": "Play Station",
     *   "precio": 569.00,
     *   ...
     * }
     *
     * Respuesta si no existe (404):
     * {
     *   "error": "Producto no encontrado con SKU: 10972379"
     * }
     */
    @GetMapping("/{sku}")
    public ResponseEntity<?> obtenerProductoPorSku(@PathVariable String sku) {
        // ↑ CAMBIO: Long → String (porque el SKU es String)

        Optional<Producto> productoOpt = productoService.buscarPorSku(sku);

        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            return ResponseEntity.ok(producto);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Producto no encontrado con SKU: " + sku));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 3: FILTRAR POR CATEGORÍA
    // ════════════════════════════════════════════════════════════════

    /**
     * GET /api/productos/categoria/{categoria}
     *
     * Lista productos de una categoría específica
     *
     * Ejemplo de petición:
     *   GET http://localhost:7000/api/productos/categoria/Tecnología
     *
     * Respuesta:
     * [
     *   {
     *     "sku": "10972379",
     *     "nombre": "Play Station",
     *     "categoria": "Tecnología",
     *     ...
     *   },
     *   ...
     * ]
     */
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable String categoria) {
        List<Producto> productos = productoService.listarPorCategoria(categoria);
        return ResponseEntity.ok(productos);
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 4: BUSCAR POR NOMBRE
    // ════════════════════════════════════════════════════════════════

    /**
     * GET /api/productos/buscar?termino=logitech
     *
     * Busca productos cuyo nombre contenga el término
     *
     * Ejemplo de petición:
     *   GET http://localhost:7000/api/productos/buscar?termino=logitech
     *
     * Respuesta:
     * [
     *   {"sku": "10849266", "nombre": "Logitech G915 X", ...},
     *   {"sku": "10868141", "nombre": "Logitech PRO X SUPERLIGHT 2 DEX", ...}
     * ]
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String termino) {
        List<Producto> productos = productoService.buscarPorNombre(termino);
        return ResponseEntity.ok(productos);
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 5: LISTAR PRODUCTOS CON STOCK
    // ════════════════════════════════════════════════════════════════

    /**
     * GET /api/productos/con-stock
     *
     * Lista productos que tienen stock disponible (stock > 0)
     *
     * Ejemplo de petición:
     *   GET http://localhost:7000/api/productos/con-stock
     */
    @GetMapping("/con-stock")
    public ResponseEntity<List<Producto>> listarConStock() {
        List<Producto> productos = productoService.listarConStock();
        return ResponseEntity.ok(productos);
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 6: CREAR PRODUCTO
    // ════════════════════════════════════════════════════════════════

    /**
     * POST /api/productos
     *
     * Crea un nuevo producto
     *
     * Ejemplo de petición:
     *   POST http://localhost:7000/api/productos
     *   Content-Type: application/json
     *
     *   Body:
     *   {
     *     "sku": "10999999",
     *     "nombre": "Ratón Logitech G502",
     *     "descripcion": "Ratón gaming con sensor de alta precisión",
     *     "precio": 79.99,
     *     "stock": 20,
     *     "categoria": "Ratones",
     *     "imagen": "https://ejemplo.com/raton.jpg"
     *   }
     *
     * Respuesta exitosa (201):
     * {
     *   "sku": "10999999",
     *   "nombre": "Ratón Logitech G502",
     *   ...
     * }
     */
    @PostMapping
    public ResponseEntity<?> crearProducto(@RequestBody Producto producto) {
        try {
            Producto productoGuardado = productoService.crearProducto(producto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(productoGuardado);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 7: ACTUALIZAR PRODUCTO
    // ════════════════════════════════════════════════════════════════

    /**
     * PUT /api/productos/{sku}
     *
     * Actualiza un producto existente
     *
     * Ejemplo de petición:
     *   PUT http://localhost:7000/api/productos/10972379
     *   Content-Type: application/json
     *
     *   Body:
     *   {
     *     "nombre": "PlayStation 5 Slim",
     *     "precio": 549.00,
     *     "stock": 10,
     *     "descripcion": "Nueva versión más compacta",
     *     "categoria": "Tecnología",
     *     "imagen": "https://..."
     *   }
     */
    @PutMapping("/{sku}")
    public ResponseEntity<?> actualizarProducto(
            @PathVariable String sku,
            @RequestBody Producto producto
    ) {
        try {
            Producto productoActualizado = productoService.actualizarProducto(sku, producto);
            return ResponseEntity.ok(productoActualizado);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 8: ELIMINAR PRODUCTO (Soft Delete)
    // ════════════════════════════════════════════════════════════════

    /**
     * DELETE /api/productos/{sku}
     *
     * Elimina (desactiva) un producto
     *
     * Ejemplo de petición:
     *   DELETE http://localhost:7000/api/productos/10972379
     *
     * Respuesta exitosa (200):
     * {
     *   "mensaje": "Producto eliminado correctamente"
     * }
     */
    @DeleteMapping("/{sku}")
    public ResponseEntity<?> eliminarProducto(@PathVariable String sku) {
        try {
            productoService.eliminarProducto(sku);

            return ResponseEntity.ok(Map.of(
                    "mensaje", "Producto eliminado correctamente"
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 9: REDUCIR STOCK
    // ════════════════════════════════════════════════════════════════

    /**
     * PUT /api/productos/{sku}/reducir-stock
     *
     * Reduce el stock de un producto (cuando se vende)
     *
     * Ejemplo de petición:
     *   PUT http://localhost:7000/api/productos/10972379/reducir-stock
     *   Content-Type: application/json
     *
     *   Body:
     *   {
     *     "cantidad": 2
     *   }
     */
    @PutMapping("/{sku}/reducir-stock")
    public ResponseEntity<?> reducirStock(
            @PathVariable String sku,
            @RequestBody Map<String, Integer> request
    ) {
        try {
            Integer cantidad = request.get("cantidad");

            if (cantidad == null || cantidad <= 0) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "La cantidad debe ser mayor a 0"));
            }

            productoService.reducirStock(sku, cantidad);

            return ResponseEntity.ok(Map.of(
                    "mensaje", "Stock reducido correctamente"
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 10: AUMENTAR STOCK
    // ════════════════════════════════════════════════════════════════

    /**
     * PUT /api/productos/{sku}/aumentar-stock
     *
     * Aumenta el stock de un producto (cuando llega inventario)
     *
     * Ejemplo de petición:
     *   PUT http://localhost:7000/api/productos/10972379/aumentar-stock
     *   Content-Type: application/json
     *
     *   Body:
     *   {
     *     "cantidad": 10
     *   }
     */
    @PutMapping("/{sku}/aumentar-stock")
    public ResponseEntity<?> aumentarStock(
            @PathVariable String sku,
            @RequestBody Map<String, Integer> request
    ) {
        try {
            Integer cantidad = request.get("cantidad");

            if (cantidad == null || cantidad <= 0) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(Map.of("error", "La cantidad debe ser mayor a 0"));
            }

            productoService.aumentarStock(sku, cantidad);

            return ResponseEntity.ok(Map.of(
                    "mensaje", "Stock aumentado correctamente"
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // ENDPOINT 11: REACTIVAR PRODUCTO
    // ════════════════════════════════════════════════════════════════

    /**
     * PUT /api/productos/{sku}/reactivar
     *
     * Reactiva un producto previamente eliminado (soft delete)
     *
     * Ejemplo de petición:
     *   PUT http://localhost:7000/api/productos/10972379/reactivar
     */
    @PutMapping("/{sku}/reactivar")
    public ResponseEntity<?> reactivarProducto(@PathVariable String sku) {
        try {
            productoService.reactivarProducto(sku);

            return ResponseEntity.ok(Map.of(
                    "mensaje", "Producto reactivado correctamente"
            ));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}