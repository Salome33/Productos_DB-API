package com.example.productos_api.repository;

import com.example.productos_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Producto
 * Proporciona métodos para acceder a los datos de productos
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /**
     * Busca un producto por su SKU
     */
    Optional<Producto> findBySku(String sku);

    /**
     * Verifica si existe un producto con el SKU dado
     */
    boolean existsBySku(String sku);

    /**
     * Busca productos por nombre (búsqueda parcial, case-insensitive)
     */
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Busca productos por estado activo
     */
    List<Producto> findByActivo(Boolean activo);

    /**
     * Busca productos por categoría ID
     */
    List<Producto> findByCategoriaId(Long categoriaId);

    /**
     * Busca productos activos de una categoría
     */
    List<Producto> findByCategoriaIdAndActivo(Long categoriaId, Boolean activo);

    /**
     * Busca productos por rango de precio
     */
    List<Producto> findByPrecioBetween(BigDecimal precioMin, BigDecimal precioMax);

    /**
     * Busca productos con stock bajo
     */
    List<Producto> findByStockLessThan(Integer stock);

    /**
     * Cuenta productos por categoría
     */
    long countByCategoriaId(Long categoriaId);

    /**
     * Obtiene productos con stock disponible
     */
    @Query("SELECT p FROM Producto p WHERE p.stock > 0 AND p.activo = true")
    List<Producto> findProductosDisponibles();

    /**
     * Busca productos por categoría y rango de precio
     */
    @Query("SELECT p FROM Producto p WHERE p.categoria.id = :categoriaId AND p.precio BETWEEN :precioMin AND :precioMax")
    List<Producto> findByCategoriaAndPrecioRange(
            @Param("categoriaId") Long categoriaId,
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax
    );

    /**
     * Busca productos ordenados por precio
     */
    List<Producto> findByActivoOrderByPrecioAsc(Boolean activo);

    /**
     * Busca productos ordenados por stock
     */
    List<Producto> findByActivoOrderByStockDesc(Boolean activo);
}