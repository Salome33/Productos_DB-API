package com.example.productos_api.service;

import com.example.productos_api.DTO.CategoriaDTO;
import com.example.productos_api.exception.BusinessException;
import com.example.productos_api.exception.ResourceNotFoundException;
import com.example.productos_api.mapper.CategoriaMapper;
import com.example.productos_api.model.Categoria;
import com.example.productos_api.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para la gestión de categorías
 * Contiene la lógica de negocio
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    /**
     * Obtiene todas las categorías
     */
    public List<CategoriaDTO> obtenerTodas() {
        List<Categoria> categorias = categoriaRepository.findAll();
        return categoriaMapper.toDTOList(categorias);
    }

    /**
     * Obtiene una categoría por ID
     */
    public CategoriaDTO obtenerPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", id));

        return categoriaMapper.toDTO(categoria);
    }

    /**
     * Obtiene una categoría con sus productos
     */
    public CategoriaDTO obtenerConProductos(Long id) {
        Categoria categoria = categoriaRepository.findByIdConProductos(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", id));

        return categoriaMapper.toDTO(categoria);
    }

    /**
     * Busca categorías por nombre
     */
    public List<CategoriaDTO> buscarPorNombre(String nombre) {
        List<Categoria> categorias = categoriaRepository.findByNombreContainingIgnoreCase(nombre);
        return categoriaMapper.toDTOList(categorias);
    }

    /**
     * Obtiene categorías activas
     */
    public List<CategoriaDTO> obtenerActivas() {
        List<Categoria> categorias = categoriaRepository.findByActivo(true);
        return categoriaMapper.toDTOList(categorias);
    }

    /**
     * Crea una nueva categoría
     */
    @Transactional
    public CategoriaDTO crear(CategoriaDTO categoriaDTO) {
        // Validar que el nombre no exista
        if (categoriaRepository.existsByNombre(categoriaDTO.getNombre())) {
            throw new BusinessException("Ya existe una categoría con el nombre: " + categoriaDTO.getNombre());
        }

        Categoria categoria = categoriaMapper.toEntity(categoriaDTO);
        Categoria categoriaGuardada = categoriaRepository.save(categoria);

        return categoriaMapper.toDTO(categoriaGuardada);
    }

    /**
     * Actualiza una categoría existente
     */
    @Transactional
    public CategoriaDTO actualizar(Long id, CategoriaDTO categoriaDTO) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", id));

        // Validar nombre único (si cambió)
        if (!categoriaExistente.getNombre().equals(categoriaDTO.getNombre())
                && categoriaRepository.existsByNombre(categoriaDTO.getNombre())) {
            throw new BusinessException("Ya existe una categoría con el nombre: " + categoriaDTO.getNombre());
        }

        categoriaMapper.updateEntityFromDTO(categoriaDTO, categoriaExistente);
        Categoria categoriaActualizada = categoriaRepository.save(categoriaExistente);

        return categoriaMapper.toDTO(categoriaActualizada);
    }

    /**
     * Elimina una categoría
     * Solo si no tiene productos asociados
     */
    @Transactional
    public void eliminar(Long id) {
        Categoria categoria = categoriaRepository.findByIdConProductos(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", id));

        // Validar que no tenga productos
        if (categoria.getProductos() != null && !categoria.getProductos().isEmpty()) {
            throw new BusinessException(
                    "No se puede eliminar la categoría porque tiene " +
                            categoria.getProductos().size() + " producto(s) asociado(s)"
            );
        }

        categoriaRepository.deleteById(id);
    }

    /**
     * Cambia el estado de una categoría
     */
    @Transactional
    public CategoriaDTO cambiarEstado(Long id, Boolean activo) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", id));

        categoria.setActivo(activo);
        Categoria categoriaActualizada = categoriaRepository.save(categoria);

        return categoriaMapper.toDTO(categoriaActualizada);
    }

    /**
     * Obtiene estadísticas de categorías
     */
    public java.util.Map<String, Object> obtenerEstadisticas() {
        long total = categoriaRepository.count();
        long activas = categoriaRepository.countByActivo(true);
        long inactivas = total - activas;

        return java.util.Map.of(
                "totalCategorias", total,
                "categoriasActivas", activas,
                "categoriasInactivas", inactivas
        );
    }
}