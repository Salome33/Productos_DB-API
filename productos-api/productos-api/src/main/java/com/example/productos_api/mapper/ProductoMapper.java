package com.example.productos_api.mapper;

import com.example.productos_api.DTO.ProductoDTO;
import com.example.productos_api.model.Producto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre Producto (Entity) y ProductoDTO
 * Maneja la transformación de datos entre capas
 */
@Component
public class ProductoMapper {

    /**
     * Convierte una entidad Producto a ProductoDTO
     *
     * @param producto Entidad a convertir
     * @return DTO con los datos del producto
     */
    public ProductoDTO toDTO(Producto producto) {
        if (producto == null) {
            return null;
        }

        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        dto.setSku(producto.getSku());
        dto.setActivo(producto.getActivo());
        dto.setFechaCreacion(producto.getFechaCreacion());
        dto.setFechaActualizacion(producto.getFechaActualizacion());

        // Agregar información de la categoría
        if (producto.getCategoria() != null) {
            dto.setCategoriaId(producto.getCategoria().getId());
            dto.setCategoriaNombre(producto.getCategoria().getNombre());
        }

        return dto;
    }

    /**
     * Convierte un ProductoDTO a entidad Producto (sin categoría)
     * La categoría debe ser asignada después
     *
     * @param dto DTO a convertir
     * @return Entidad con los datos del DTO (sin categoría)
     */
    public Producto toEntity(ProductoDTO dto) {
        if (dto == null) {
            return null;
        }

        Producto producto = new Producto();
        producto.setId(dto.getId());
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setSku(dto.getSku());
        producto.setActivo(dto.getActivo() != null ? dto.getActivo() : true);

        // La categoría debe ser asignada en el servicio
        return producto;
    }

    /**
     * Actualiza una entidad existente con datos del DTO
     * No actualiza la categoría ni el ID
     *
     * @param dto DTO con los nuevos datos
     * @param producto Entidad existente a actualizar
     */
    public void updateEntityFromDTO(ProductoDTO dto, Producto producto) {
        if (dto == null || producto == null) {
            return;
        }

        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setSku(dto.getSku());

        if (dto.getActivo() != null) {
            producto.setActivo(dto.getActivo());
        }
    }

    /**
     * Convierte una lista de entidades a lista de DTOs
     *
     * @param productos Lista de entidades
     * @return Lista de DTOs
     */
    public List<ProductoDTO> toDTOList(List<Producto> productos) {
        if (productos == null) {
            return null;
        }

        return productos.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}