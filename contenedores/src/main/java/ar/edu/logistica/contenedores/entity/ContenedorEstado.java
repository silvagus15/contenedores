package ar.edu.logistica.contenedores.entity;


/**
 * Define los posibles estados en el ciclo de vida de un Contenedor.
 * Este enum es fundamental para la lógica de negocio en el módulo Logistica
 * para saber si un contenedor está disponible para un nuevo traslado.
 */
public enum ContenedorEstado {
    /**
     * Contenedor disponible, listo para ser asignado a una solicitud. (Estado inicial)
     */
    DISPONIBLE,
    
    /**
     * El contenedor ha sido asignado a una solicitud y está en proceso de carga.
     */
    ASIGNADO,

    /**
     * El contenedor ha sido cargado en un camión.
     */
    CARGADO,

    /**
     * El contenedor está siendo transportado entre el origen y el destino.
     */
    EN_TRANSITO,

    /**
     * El contenedor ha llegado a su destino y ha sido descargado.
     */
    ENTREGADO,

    /**
     * El contenedor está temporalmente fuera de servicio (ej: por avería o inspección).
     */
    FUERA_DE_SERVICIO
}