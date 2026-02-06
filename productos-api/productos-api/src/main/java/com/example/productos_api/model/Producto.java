package com.example.productos_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad Producto
 * Representa un producto en la base de datos
 *
 * Relación: Un producto pertenece a una categoría (ManyToOne)
 */
@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    /**
     * ID único del producto
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del producto
     */
    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;

    /**
     * Descripción del producto
     */
    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    /**
     * Precio del producto
     *
     * precision: Total de dígitos (10)
     * scale: Dígitos decimales (2)
     * Ejemplo: 99999999.99
     */
    @Column(name = "precio", nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    /**
     * Stock disponible del producto
     */
    @Column(name = "stock", nullable = false)
    private Integer stock = 0;

    /**
     * Código SKU único del producto
     */
    @Column(name = "sku", unique = true, length = 50)
    private String sku;

    /**
     * Estado activo/inactivo
     */
    @Column(name = "activo", columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean activo = true;

    /**
     * Fecha de creación
     */
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de última actualización
     */
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    /**
     * Relación ManyToOne con Categoría
     * Muchos productos pueden pertenecer a una categoría
     *
     * fetch: EAGER = carga la categoría siempre junto con el producto
     * optional: false = un producto DEBE tener una categoría
     */
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false, foreignKey = @ForeignKey(name = "fk_producto_categoria"))
    private Categoria categoria;

    /**
     * Método ejecutado antes de persistir
     */
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
        if (activo == null) {
            activo = true;
        }
        if (stock == null) {
            stock = 0;
        }
    }

    /**
     * Método ejecutado antes de actualizar
     */
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
}