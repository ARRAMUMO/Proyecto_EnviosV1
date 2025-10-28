package com.envios.proyecto_envios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Calificacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCalificacion")
    private Integer idCalificacion;

    @OneToOne
    @JoinColumn(name = "idEnvio", nullable = false)
    private Envio envio;

    @ManyToOne
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idMensajero", nullable = false)
    private Mensajero mensajero;

    @Min(1)
    @Max(5)
    @Column(name = "puntuacion", nullable = false)
    private Integer puntuacion;

    @Column(name = "comentario", columnDefinition = "TEXT")
    private String comentario;

    @Column(name = "fechaCalificacion")
    private LocalDateTime fechaCalificacion;

    @PrePersist
    protected void onCreate() {
        if (fechaCalificacion == null) {
            fechaCalificacion = LocalDateTime.now();
        }
    }
}