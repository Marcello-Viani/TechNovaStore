package com.technovastore.backend.Service;

import com.technovastore.backend.Entity.Producto;
import com.technovastore.backend.Repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * SERVICIO DE PRODUCTOS
 *
 * Contiene la lógica de negocio relacionada con productos
 */
@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // ========================================
    // MÉTODOS DE CONSULTA
    // ========================================

    /**
     * Listar todos los productos activos
     */
    public List<Producto> listarProductos() {
        return productoRepository.findByActivoTrue();
    }

    /**
     * Buscar producto por SKU
     *
     * @param sku SKU del producto (ej: "10972379")
     * @return Optional<Producto> (puede estar vacío si no existe)
     */
    public Optional<Producto> buscarPorSku(String sku) {
        return productoRepository.findById(sku);
    }

    /**
     * Listar productos por categoría
     */
    public List<Producto> listarPorCategoria(String categoria) {
        return productoRepository.findByCategoriaAndActivoTrue(categoria);
    }

    /**
     * Buscar productos por nombre (búsqueda parcial)
     */
    public List<Producto> buscarPorNombre(String termino) {
        return productoRepository.findByNombreContainingIgnoreCase(termino);
    }

    /**
     * Listar productos con stock disponible
     */
    public List<Producto> listarConStock() {
        return productoRepository.findByStockGreaterThan(0);
    }

    // ========================================
    // MÉTODOS DE MODIFICACIÓN
    // ========================================

    /**
     * Crear un nuevo producto
     */
    public Producto crearProducto(Producto producto) {
        // Validaciones
        if (producto.getSku() == null || producto.getSku().isBlank()) {
            throw new IllegalArgumentException("El SKU es obligatorio");
        }

        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }

        if (producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }

        if (producto.getStock() == null || producto.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        if (producto.getCategoria() == null || producto.getCategoria().isBlank()) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }

        // Verificar que el SKU no exista ya
        if (productoRepository.findById(producto.getSku()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un producto con el SKU: " + producto.getSku());
        }

        return productoRepository.save(producto);
    }

    /**
     * Actualizar un producto existente
     */
    public Producto actualizarProducto(String sku, Producto productoActualizado) {
        Optional<Producto> productoOpt = productoRepository.findById(sku);

        if (productoOpt.isEmpty()) {
            throw new IllegalArgumentException("Producto no encontrado con SKU: " + sku);
        }

        Producto producto = productoOpt.get();

        // Actualizar campos (el SKU NO se puede cambiar, es la clave primaria)
        producto.setNombre(productoActualizado.getNombre());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setStock(productoActualizado.getStock());
        producto.setCategoria(productoActualizado.getCategoria());
        producto.setImagen(productoActualizado.getImagen());

        return productoRepository.save(producto);
    }

    /**
     * Eliminar producto (eliminación lógica)
     * No lo borra de verdad, solo lo marca como inactivo
     */
    public void eliminarProducto(String sku) {
        Optional<Producto> productoOpt = productoRepository.findById(sku);

        if (productoOpt.isEmpty()) {
            throw new IllegalArgumentException("Producto no encontrado con SKU: " + sku);
        }

        Producto producto = productoOpt.get();
        producto.setActivo(false);
        productoRepository.save(producto);
    }

    /**
     * Eliminar producto (eliminación física)
     * Lo borra definitivamente de la base de datos
     */
    public void eliminarProductoFisicamente(String sku) {
        if (!productoRepository.existsById(sku)) {
            throw new IllegalArgumentException("Producto no encontrado con SKU: " + sku);
        }

        productoRepository.deleteById(sku);
    }

    /**
     * Reducir stock de un producto
     */
    public void reducirStock(String sku, Integer cantidad) {
        Optional<Producto> productoOpt = productoRepository.findById(sku);

        if (productoOpt.isEmpty()) {
            throw new IllegalArgumentException("Producto no encontrado con SKU: " + sku);
        }

        Producto producto = productoOpt.get();

        // Validar que hay suficiente stock
        if (producto.getStock() < cantidad) {
            throw new IllegalArgumentException(
                    "Stock insuficiente para el producto " + producto.getNombre() +
                            ". Disponible: " + producto.getStock() +
                            ", Solicitado: " + cantidad
            );
        }

        // Reducir el stock
        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);
    }

    /**
     * Aumentar stock de un producto
     */
    public void aumentarStock(String sku, Integer cantidad) {
        Optional<Producto> productoOpt = productoRepository.findById(sku);

        if (productoOpt.isEmpty()) {
            throw new IllegalArgumentException("Producto no encontrado con SKU: " + sku);
        }

        Producto producto = productoOpt.get();
        producto.setStock(producto.getStock() + cantidad);
        productoRepository.save(producto);
    }

    /**
     * Reactivar un producto (marcarlo como activo de nuevo)
     */
    public void reactivarProducto(String sku) {
        Optional<Producto> productoOpt = productoRepository.findById(sku);

        if (productoOpt.isEmpty()) {
            throw new IllegalArgumentException("Producto no encontrado con SKU: " + sku);
        }

        Producto producto = productoOpt.get();
        producto.setActivo(true);
        productoRepository.save(producto);
    }
}