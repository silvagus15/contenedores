package ar.edu.logistica.clientes.repository;

import ar.edu.logistica.clientes.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
    
    /**
     * Permite buscar un cliente por su número de documento (Requisito implícito de unicidad).
     * @param documento Número de documento.
     * @return Cliente encontrado, o null si no existe.
     */
    Cliente findByDocumento(String documento);
}