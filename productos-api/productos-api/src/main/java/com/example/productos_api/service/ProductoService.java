package com.example.productos_api.service;

import com.example.productos_api.DTO.ProductoDTO;
import com.example.productos_api.exception.BusinessException;
import com.example.productos_api.exception.ResourceNotFoundException;
import com.example.productos_api.mapper.ProductoMapper;
import com.example.productos_api.model.Categoria;
import com.example.productos_api.model.Producto;
import com.example.productos_api.repository.CategoriaRepository;
import com.example.productos_api.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Servicio para la gestión de productos
 * Contiene la lógica de negocio
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProductoMapper productoMapper;

    /**
     * Obtiene todos los productos
     */
    public List<ProductoDTO> obtenerTodos() {
        List<Producto> productos = productoRepository.findAll();
        return productoMapper.toDTOList(productos);
    }

    /**
     * Obtiene un producto por ID
     */
    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", id));

        return productoMapper.toDTO(producto);
    }

    /**
     * Busca productos por nombre
     */
    public List<ProductoDTO> buscarPorNombre(String nombre) {
        List<Producto> productos = productoRepository.findByNombreContainingIgnoreCase(nombre);
        return productoMapper.toDTOList(productos);
    }

    /**
     * Obtiene productos por categoría
     */
    public List<ProductoDTO> obtenerPorCategoria(Long categoriaId) {
        // Verificar que la categoría existe
        if (!categoriaRepository.existsById(categoriaId)) {
            throw new ResourceNotFoundException("Categoría", "id", categoriaId);
        }

        List<Producto> productos = productoRepository.findByCategoriaId(categoriaId);
        return productoMapper.toDTOList(productos);
    }

    /**
     * Obtiene productos activos
     */
    public List<ProductoDTO> obtenerActivos() {
        List<Producto> productos = productoRepository.findByActivo(true);
        return productoMapper.toDTOList(productos);
    }

    /**
     * Obtiene productos disponibles (con stock)
     */
    public List<ProductoDTO> obtenerDisponibles() {
        List<Producto> productos = productoRepository.findProductosDisponibles();
        return productoMapper.toDTOList(productos);
    }

    /**
     * Busca productos por rango de precio
     */
    public List<ProductoDTO> buscarPorRangoPrecio(BigDecimal precioMin, BigDecimal precioMax) {
        if (precioMin.compareTo(precioMax) > 0) {
            throw new BusinessException("El precio mínimo no puede ser mayor al precio máximo");
        }

        List<Producto> productos = productoRepository.findByPrecioBetween(precioMin, precioMax);
        return productoMapper.toDTOList(productos);
    }

    /**
     * Obtiene productos con stock bajo
     */
    public List<ProductoDTO> obtenerStockBajo(Integer stockMinimo) {
        List<Producto> productos = productoRepository.findByStockLessThan(stockMinimo);
        return productoMapper.toDTOList(productos);
    }

    /**
     * Crea un nuevo producto
     */
    @Transactional
    public ProductoDTO crear(ProductoDTO productoDTO) {
        // Validar que la categoría existe
        Categoria categoria = categoriaRepository.findById(productoDTO.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", productoDTO.getCategoriaId()));

        // Validar SKU único (si se proporciona)
        if (productoDTO.getSku() != null && productoRepository.existsBySku(productoDTO.getSku())) {
            throw new BusinessException("Ya existe un producto con el SKU: " + productoDTO.getSku());
        }

        Producto producto = productoMapper.toEntity(productoDTO);
        producto.setCategoria(categoria);

        Producto productoGuardado = productoRepository.save(producto);

        return productoMapper.toDTO(productoGuardado);
    }

    /**
     * Actualiza un producto existente
     */
    @Transactional
    public ProductoDTO actualizar(Long id, ProductoDTO productoDTO) {
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", id));

        // Validar SKU único (si cambió)
        if (productoDTO.getSku() != null
                && !productoDTO.getSku().equals(productoExistente.getSku())
                && productoRepository.existsBySku(productoDTO.getSku())) {
            throw new BusinessException("Ya existe un producto con el SKU: " + productoDTO.getSku());
        }

        // Actualizar categoría si cambió
        if (!productoExistente.getCategoria().getId().equals(productoDTO.getCategoriaId())) {
            Categoria nuevaCategoria = categoriaRepository.findById(productoDTO.getCategoriaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Categoría", "id", productoDTO.getCategoriaId()));
            productoExistente.setCategoria(nuevaCategoria);
        }

        productoMapper.updateEntityFromDTO(productoDTO, productoExistente);
        Producto productoActualizado = productoRepository.save(productoExistente);

        return productoMapper.toDTO(productoActualizado);
    }

    /**
     * Elimina un producto
     */
    @Transactional
    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto", "id", id);
        }

        productoRepository.deleteById(id);
    }

    /**
     * Cambia el estado de un producto
     */
    @Transactional
    public ProductoDTO cambiarEstado(Long id, Boolean activo) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", id));

        producto.setActivo(activo);
        Producto productoActualizado = productoRepository.save(producto);

        return productoMapper.toDTO(productoActualizado);
    }

    /**
     * Actualiza el stock de un producto
     */
    @Transactional
    public ProductoDTO actualizarStock(Long id, Integer cantidad) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", id));

        int nuevoStock = producto.getStock() + cantidad;

        if (nuevoStock < 0) {
            throw new BusinessException("Stock insuficiente. Stock actual: " + producto.getStock());
        }

        producto.setStock(nuevoStock);
        Producto productoActualizado = productoRepository.save(producto);

        return productoMapper.toDTO(productoActualizado);
    }

    /**
     * Obtiene estadísticas de productos
     */
    public java.util.Map<String, Object> obtenerEstadisticas() {
        long total = productoRepository.count();
        long activos = productoRepository.findByActivo(true).size();
        long conStock = productoRepository.findProductosDisponibles().size();

        return java.util.Map.of(
                "totalProductos", total,
                "productosActivos", activos,
                "productosConStock", conStock,
                "productosSinStock", total - conStock
        );
    }
}