package com.example.productos_api.repository;

import com.example.productos_api.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Categoría
 * Proporciona métodos para acceder a los datos de categorías
 */
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /**
     * Busca una categoría por su nombre
     */
    Optional<Categoria> findByNombre(String nombre);

    /**
     * Verifica si existe una categoría con el nombre dado
     */
    boolean existsByNombre(String nombre);

    /**
     * Busca categorías por estado activo
     */
    List<Categoria> findByActivo(Boolean activo);

    /**
     * Busca categorías cuyo nombre contenga el texto dado (ignorando mayúsculas)
     */
    List<Categoria> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Cuenta el número de categorías activas
     */
    long countByActivo(Boolean activo);

    /**
     * Obtiene categorías con sus productos (evita N+1 queries)
     * JOIN FETCH carga los productos junto con la categoría
     */
    @Query("SELECT DISTINCT c FROM Categoria c LEFT JOIN FETCH c.productos WHERE c.activo = true")
    List<Categoria> findAllActivasConProductos();

    /**
     * Obtiene una categoría con sus productos
     */
    @Query("SELECT c FROM Categoria c LEFT JOIN FETCH c.productos WHERE c.id = :id")
    Optional<Categoria> findByIdConProductos(Long id);
}