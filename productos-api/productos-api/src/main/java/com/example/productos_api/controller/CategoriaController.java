package com.example.productos_api.controller;

import com.example.productos_api.DTO.CategoriaDTO;
import com.example.productos_api.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestionar categorías
 * Expone los endpoints de la API para categorías
 */
@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    /**
     * GET /api/categorias
     * Obtiene todas las categorías
     */
    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> obtenerTodas() {
        List<CategoriaDTO> categorias = categoriaService.obtenerTodas();
        return ResponseEntity.ok(categorias);
    }

    /**
     * GET /api/categorias/{id}
     * Obtiene una categoría por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> obtenerPorId(@PathVariable Long id) {
        CategoriaDTO categoria = categoriaService.obtenerPorId(id);
        return ResponseEntity.ok(categoria);
    }

    /**
     * GET /api/categorias/{id}/productos
     * Obtiene una categoría con sus productos
     */
    @GetMapping("/{id}/productos")
    public ResponseEntity<CategoriaDTO> obtenerConProductos(@PathVariable Long id) {
        CategoriaDTO categoria = categoriaService.obtenerConProductos(id);
        return ResponseEntity.ok(categoria);
    }

    /**
     * GET /api/categorias/buscar?nombre=...
     * Busca categorías por nombre
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<CategoriaDTO>> buscarPorNombre(@RequestParam String nombre) {
        List<CategoriaDTO> categorias = categoriaService.buscarPorNombre(nombre);
        return ResponseEntity.ok(categorias);
    }

    /**
     * GET /api/categorias/activas
     * Obtiene solo categorías activas
     */
    @GetMapping("/activas")
    public ResponseEntity<List<CategoriaDTO>> obtenerActivas() {
        List<CategoriaDTO> categorias = categoriaService.obtenerActivas();
        return ResponseEntity.ok(categorias);
    }

    /**
     * GET /api/categorias/estadisticas
     * Obtiene estadísticas de categorías
     */
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        Map<String, Object> estadisticas = categoriaService.obtenerEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }

    /**
     * POST /api/categorias
     * Crea una nueva categoría
     */
    @PostMapping
    public ResponseEntity<CategoriaDTO> crear(@Valid @RequestBody CategoriaDTO categoriaDTO) {
        CategoriaDTO nuevaCategoria = categoriaService.crear(categoriaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCategoria);
    }

    /**
     * PUT /api/categorias/{id}
     * Actualiza una categoría existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody CategoriaDTO categoriaDTO) {
        CategoriaDTO categoriaActualizada = categoriaService.actualizar(id, categoriaDTO);
        return ResponseEntity.ok(categoriaActualizada);
    }

    /**
     * DELETE /api/categorias/{id}
     * Elimina una categoría
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.ok(Map.of("mensaje", "Categoría eliminada correctamente"));
    }

    /**
     * PATCH /api/categorias/{id}/estado?activo=true
     * Cambia el estado de una categoría
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<CategoriaDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam Boolean activo) {
        CategoriaDTO categoria = categoriaService.cambiarEstado(id, activo);
        return ResponseEntity.ok(categoria);
    }
}