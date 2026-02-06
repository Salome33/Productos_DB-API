package com.example.productos_api.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para transferencia de datos de Categoría
 * Se usa para enviar/recibir datos sin exponer la entidad directamente
 */
@Data
@NoArgsConstructor
@AllArgsConstructor

public class CategoriaDTO {

    /**
     * ID de la categoría (no se envía en POST, solo en respuestas)
     */
    private Long id;

    /**
     * Nombre de la categoría
     */
    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    /**
     * Descripción de la categoría
     */
    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    private String descripcion;

    /**
     * Estado activo/inactivo
     */
    private Boolean activo;

    /**
     * Fecha de creación (solo lectura)
     */
    private LocalDateTime fechaCreacion;

    /**
     * Fecha de actualización (solo lectura)
     */
    private LocalDateTime fechaActualizacion;

    /**
     * Número de productos en esta categoría (calculado)
     */
    private Integer totalProductos;
}