package com.example.productos_api.mapper;

import com.example.productos_api.DTO.CategoriaDTO;
import com.example.productos_api.model.Categoria;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre Categoria (Entity) y CategoriaDTO
 * Maneja la transformación de datos entre capas
 */
@Component
public class CategoriaMapper {

    /**
     * Convierte una entidad Categoria a CategoriaDTO
     *
     * @param categoria Entidad a convertir
     * @return DTO con los datos de la categoría
     */
    public CategoriaDTO toDTO(Categoria categoria) {
        if (categoria == null) {
            return null;
        }

        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(categoria.getId());
        dto.setNombre(categoria.getNombre());
        dto.setDescripcion(categoria.getDescripcion());
        dto.setActivo(categoria.getActivo());
        dto.setFechaCreacion(categoria.getFechaCreacion());
        dto.setFechaActualizacion(categoria.getFechaActualizacion());

        // Calcular total de productos (si la lista está cargada)
        if (categoria.getProductos() != null) {
            dto.setTotalProductos(categoria.getProductos().size());
        }

        return dto;
    }

    /**
     * Convierte un CategoriaDTO a entidad Categoria
     *
     * @param dto DTO a convertir
     * @return Entidad con los datos del DTO
     */
    public Categoria toEntity(CategoriaDTO dto) {
        if (dto == null) {
            return null;
        }

        Categoria categoria = new Categoria();
        categoria.setId(dto.getId());
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());
        categoria.setActivo(dto.getActivo() != null ? dto.getActivo() : true);

        return categoria;
    }

    /**
     * Actualiza una entidad existente con datos del DTO
     *
     * @param dto DTO con los nuevos datos
     * @param categoria Entidad existente a actualizar
     */
    public void updateEntityFromDTO(CategoriaDTO dto, Categoria categoria) {
        if (dto == null || categoria == null) {
            return;
        }

        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());

        if (dto.getActivo() != null) {
            categoria.setActivo(dto.getActivo());
        }
    }

    /**
     * Convierte una lista de entidades a lista de DTOs
     *
     * @param categorias Lista de entidades
     * @return Lista de DTOs
     */
    public List<CategoriaDTO> toDTOList(List<Categoria> categorias) {
        if (categorias == null) {
            return null;
        }

        return categorias.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
}