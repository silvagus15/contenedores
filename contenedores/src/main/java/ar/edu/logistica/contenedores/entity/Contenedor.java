package ar.edu.logistica.contenedores.entity;

import ar.edu.logistica.contenedores.entity.ContenedorEstado;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "contenedor")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contenedor {

    @Id
    @Column(name = "id_contenedor", length = 50)
    @NotBlank(message = "El identificador del contenedor es obligatorio")
    private String idContenedor; 

    @NotNull(message = "El cliente es obligatorio")
    @Column(name = "id_cliente", nullable = false)
    private UUID idCliente; // FK al MS Clientes (solo el ID)

    @Positive(message = "El peso debe ser mayor a 0")
    @Column(name = "peso_kg", nullable = false)
    private Double pesoKg; // Requisito 11: Capacidad en peso

    @Positive(message = "El alto debe ser mayor a 0")
    @Column(name = "alto_m", nullable = false)
    private Double altoM;

    @Positive(message = "El ancho debe ser mayor a 0")
    @Column(name = "ancho_m", nullable = false)
    private Double anchoM;

    @Positive(message = "El largo debe ser mayor a 0")
    @Column(name = "largo_m", nullable = false)
    private Double largoM;

    // El volumen se calcula y se almacena (Requisito 11: Capacidad en volumen)
    @Column(name = "volumen_m3", nullable = false)
    private Double volumenM3; 

    // Mapeo a String: Usar el nombre del Enum en la columna de la DB
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 30)
    private ContenedorEstado estado;

    /**
     * Calcula y establece el volumen M3 y el estado inicial antes de persistir.
     */
    @PrePersist
    @PreUpdate
    public void calcularVolumen() {
        // Cálculo del volumen: Alto * Ancho * Largo
        if (altoM != null && anchoM != null && largoM != null) {
            this.volumenM3 = altoM * anchoM * largoM;
        }
        // Estado inicial del contenedor cuando es creado: DISPONIBLE
        if (this.estado == null) {
            this.estado = ContenedorEstado.DISPONIBLE;
        }
    }
}