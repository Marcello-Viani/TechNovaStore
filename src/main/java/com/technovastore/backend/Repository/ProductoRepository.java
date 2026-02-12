package com.technovastore.backend.Repository;

import com.technovastore.backend.Entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORIO DE PRODUCTOS
 *
 * Interfaz para acceso a datos de productos
 * Spring Data JPA genera automáticamente las implementaciones
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, String> {

    /**
     * Buscar productos por categoría
     *
     * Query generado: SELECT * FROM Producto WHERE categoria = ?
     */
    List<Producto> findByCategoria(String categoria);

    /**
     * Buscar productos activos
     *
     * Query generado: SELECT * FROM Producto WHERE activo = TRUE
     *
     * NOTA: Solo funciona si agregaste el campo "activo" a tu tabla SQL
     */
    List<Producto> findByActivoTrue();

    /**
     * Buscar productos por categoría que estén activos
     *
     * Query generado: SELECT * FROM Producto WHERE categoria = ? AND activo = TRUE
     */
    List<Producto> findByCategoriaAndActivoTrue(String categoria);

    /**
     * Buscar productos por nombre (búsqueda parcial, sin importar mayúsculas)
     *
     * SELECT * FROM Producto WHERE LOWER(nombre) LIKE LOWER(CONCAT('%', ?, '%'))
     *
     * Ejemplo: findByNombreContainingIgnoreCase("logitech")
     * → Encuentra "Logitech G915", "LOGITECH PRO", etc.
     */
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Buscar productos con stock mayor a un valor
     *
     * Query generado: SELECT * FROM Producto WHERE stock > ?
     */
    List<Producto> findByStockGreaterThan(Integer stock);

    /**
     * Buscar producto por SKU (heredado de JpaRepository)
     *
     * Ya está disponible como: findById(String sku)
     */
}