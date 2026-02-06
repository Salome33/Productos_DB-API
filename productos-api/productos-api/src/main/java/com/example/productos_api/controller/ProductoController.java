package com.example.productos_api.controller;

import com.example.productos_api.DTO.ProductoDTO;
import com.example.productos_api.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar productos
 * Expone los endpoints de la API para productos
 */
@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    /**
     * GET /api/productos
     * Obtiene todos los productos
     */
    @GetMapping
    public ResponseEntity<List<ProductoDTO>> obtenerTodos() {
        List<ProductoDTO> productos = productoService.obtenerTodos();
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/{id}
     * Obtiene un producto por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> obtenerPorId(@PathVariable Long id) {
        ProductoDTO producto = productoService.obtenerPorId(id);
        return ResponseEntity.ok(producto);
    }

    /**
     * GET /api/productos/buscar?nombre=...
     * Busca productos por nombre
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoDTO>> buscarPorNombre(@RequestParam String nombre) {
        List<ProductoDTO> productos = productoService.buscarPorNombre(nombre);
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/categoria/{categoriaId}
     * Obtiene productos de una categoría específica
     */
    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<ProductoDTO>> obtenerPorCategoria(@PathVariable Long categoriaId) {
        List<ProductoDTO> productos = productoService.obtenerPorCategoria(categoriaId);
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/activos
     * Obtiene solo productos activos
     */
    @GetMapping("/activos")
    public ResponseEntity<List<ProductoDTO>> obtenerActivos() {
        List<ProductoDTO> productos = productoService.obtenerActivos();
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/disponibles
     * Obtiene productos con stock disponible
     */
    @GetMapping("/disponibles")
    public ResponseEntity<List<ProductoDTO>> obtenerDisponibles() {
        List<ProductoDTO> productos = productoService.obtenerDisponibles();
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/precio?min=10&max=100
     * Busca productos por rango de precio
     */
    @GetMapping("/precio")
    public ResponseEntity<List<ProductoDTO>> buscarPorRangoPrecio(
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {
        List<ProductoDTO> productos = productoService.buscarPorRangoPrecio(min, max);
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/stock-bajo?minimo=10
     * Obtiene productos con stock bajo
     */
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<ProductoDTO>> obtenerStockBajo(@RequestParam Integer minimo) {
        List<ProductoDTO> productos = productoService.obtenerStockBajo(minimo);
        return ResponseEntity.ok(productos);
    }

    /**
     * GET /api/productos/estadisticas
     * Obtiene estadísticas de productos
     */
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        Map<String, Object> estadisticas = productoService.obtenerEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }

    /**
     * POST /api/productos
     * Crea un nuevo producto
     */
    @PostMapping
    public ResponseEntity<ProductoDTO> crear(@Valid @RequestBody ProductoDTO productoDTO) {
        ProductoDTO nuevoProducto = productoService.crear(productoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }

    /**
     * PUT /api/productos/{id}
     * Actualiza un producto existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProductoDTO productoDTO) {
        ProductoDTO productoActualizado = productoService.actualizar(id, productoDTO);
        return ResponseEntity.ok(productoActualizado);
    }

    /**
     * DELETE /api/productos/{id}
     * Elimina un producto
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Producto eliminado correctamente"));
    }

    /**
     * PATCH /api/productos/{id}/estado?activo=true
     * Cambia el estado de un producto
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<ProductoDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam Boolean activo) {
        ProductoDTO producto = productoService.cambiarEstado(id, activo);
        return ResponseEntity.ok(producto);
    }

    /**
     * PATCH /api/productos/{id}/stock?cantidad=10
     * Actualiza el stock de un producto
     * Cantidad positiva: suma, cantidad negativa: resta
     */
    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductoDTO> actualizarStock(
            @PathVariable Long id,
            @RequestParam Integer cantidad) {
        ProductoDTO producto = productoService.actualizarStock(id, cantidad);
        return ResponseEntity.ok(producto);
    }
}