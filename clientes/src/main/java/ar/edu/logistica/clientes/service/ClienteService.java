package ar.edu.logistica.clientes.service;

import ar.edu.logistica.clientes.entity.Cliente;
import ar.edu.logistica.clientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

/**
 * Servicio de lógica de negocio para la gestión de Clientes.
 * Implementa la búsqueda y registro del cliente, asegurando unicidad.
 */
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    /**
     * Registra un nuevo cliente o actualiza uno existente.
     * @param cliente Datos del cliente.
     * @return Cliente guardado.
     */
    public Cliente saveCliente(Cliente cliente) {
        // En un TPI real, aquí se podría añadir lógica para:
        // 1. Evitar la duplicación de email o documento antes de guardar (además de la restricción de DB)
        // 2. Encriptar datos sensibles si fuera necesario.
        return clienteRepository.save(cliente);
    }

    /**
     * Obtiene un cliente por su ID UUID.
     * @param id ID del cliente.
     * @return Cliente encontrado.
     */
    public Optional<Cliente> getClienteById(UUID id) {
        return clienteRepository.findById(id);
    }

    /**
     * Busca un cliente por su número de documento. Útil para verificar si el cliente ya existe
     * al registrar una nueva solicitud de transporte (Requisito 1.2).
     * @param documento Número de documento.
     * @return Cliente encontrado o Optional.empty().
     */
    public Optional<Cliente> getClienteByDocumento(String documento) {
        return Optional.ofNullable(clienteRepository.findByDocumento(documento));
    }
}