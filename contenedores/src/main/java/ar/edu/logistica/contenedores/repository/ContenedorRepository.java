package ar.edu.logistica.contenedores.repository;

import ar.edu.logistica.contenedores.entity.Contenedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio JPA para la entidad Contenedor.
 */
@Repository
public interface ContenedorRepository extends JpaRepository<Contenedor, String> {
    // Aquí puedes añadir métodos de búsqueda si son necesarios (ej: findByEstado)
}