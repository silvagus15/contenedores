package ar.edu.logistica.contenedores.service;

import ar.edu.logistica.contenedores.entity.*;
import ar.edu.logistica.contenedores.repository.ContenedorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Servicio de lógica de negocio para la gestión de Contenedores.
 */
@Service
@RequiredArgsConstructor
public class ContenedorService {

    private final ContenedorRepository contenedorRepository;

    /**
     * Registra un nuevo contenedor. 
     * El volumen y el estado inicial se calculan en la entidad (@PrePersist).
     */
    public Contenedor saveContenedor(Contenedor contenedor) {
        return contenedorRepository.save(contenedor);
    }

    /**
     * Obtiene un contenedor por su ID alfanumérico.
     */
    public Optional<Contenedor> getContenedorById(String id) {
        return contenedorRepository.findById(id);
    }

    /**
     * Actualiza el estado de un contenedor (utilizado por Logistica al iniciar/finalizar tramo).
     */
    public Optional<Contenedor> updateEstado(String id, ContenedorEstado nuevoEstado) {
        return contenedorRepository.findById(id).map(contenedor -> {
            contenedor.setEstado(nuevoEstado);
            return contenedorRepository.save(contenedor);
        });
    }
}