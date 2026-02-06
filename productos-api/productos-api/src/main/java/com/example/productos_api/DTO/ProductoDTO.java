package com.example.productos_api.DTO;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para transferencia de datos de Producto
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {

    /**
     * ID del producto (no se envía en POST, solo en respuestas)
     */
    private Long id;

    /**
     * Nombre del producto
     */
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 3, max = 200, message = "El nombre debe tener entre 3 y 200 caracteres")
    private String nombre;

    /**
     * Descripción del producto
     */
    @Size(max = 1000, message = "La descripción no puede superar los 1000 caracteres")
    private String descripcion;

    /**
     * Precio del producto
     */
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Digits(integer = 8, fraction = 2, message = "El precio no puede tener más de 8 dígitos enteros y 2 decimales")
    private BigDecimal precio;

    /**
     * Stock disponible
     */
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    /**
     * Código SKU único
     */
    @Size(max = 50, message = "El SKU no puede superar los 50 caracteres")
    private String sku;

    /**
     * Estado activo/inactivo
     */
    private Boolean activo;

    /**
     * ID de la categoría a la que pertenece
     */
    @NotNull(message = "La categoría es obligatoria")
    private Long categoriaId;

    /**
     * Nombre de la categoría (solo para respuestas)
     */
    private String categoriaNombre;

    /**
     * Fecha de creación (solo lectura)
     */
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de actualización (solo lectura)
     */
    private LocalDateTime fechaActualizacion;
}