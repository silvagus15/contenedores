package ar.edu.logistica.clientes.controller;

import ar.edu.logistica.clientes.entity.Cliente;
import ar.edu.logistica.clientes.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Controlador REST para la gestión de la entidad Cliente.
 * Mapeado por el API Gateway en la ruta /clientes.
 */
@RestController
@RequestMapping("/clientes") // Endpoint mapeado en Gateway
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService; 

    /**
     * Requisito 1.2: Permite crear o actualizar un cliente.
     * Es consumido por Logistica al crear una Solicitud si el cliente no existe.
     * Requiere validación de rol (ej: CLIENTE, OPERADOR).
     */
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@Valid @RequestBody Cliente cliente) {
        // En un escenario real, aquí se verificaría el rol (CLIENTE o OPERADOR)
        Cliente nuevoCliente = clienteService.saveCliente(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    /**
     * Permite a otros MS (Logistica) consultar los datos de un cliente por ID (UUID).
     */
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerCliente(@PathVariable UUID id) {
        return clienteService.getClienteById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Requisito 1.2: Permite a Logistica verificar si un cliente existe por número de documento.
     */
    @GetMapping("/documento/{documento}")
    public ResponseEntity<Cliente> obtenerClientePorDocumento(@PathVariable String documento) {
        return clienteService.getClienteByDocumento(documento)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}