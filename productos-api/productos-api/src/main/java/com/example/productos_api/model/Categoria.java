package com.example.productos_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Categoría
 * Representa una categoría de productos en la base de datos
 *
 * Relación: Una categoría puede tener muchos productos (OneToMany)
 */
@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    /**
     * ID único de la categoría
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre de la categoría (único)
     */
    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    /**
     * Descripción de la categoría
     */
    @Column(name = "descripcion", length = 500)
    private String descripcion;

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
     * Relación OneToMany con Producto
     * Una categoría puede tener muchos productos
     *
     * mappedBy: Indica que el lado propietario de la relación está en Producto.categoria
     * cascade: Operaciones en cascada (cuando se elimina categoría, se eliminan productos)
     * orphanRemoval: Elimina productos huérfanos (sin categoría)
     * fetch: LAZY = carga los productos solo cuando se accede a ellos
     */
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Producto> productos = new ArrayList<>();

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
    }

    /**
     * Método ejecutado antes de actualizar
     */
    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    /**
     * Método helper para agregar producto a la categoría
     * Mantiene la sincronización bidireccional
     */
    public void addProducto(Producto producto) {
        productos.add(producto);
        producto.setCategoria(this);
    }

    /**
     * Método helper para remover producto de la categoría
     * Mantiene la sincronización bidireccional
     */
    public void removeProducto(Producto producto) {
        productos.remove(producto);
        producto.setCategoria(null);
    }
}