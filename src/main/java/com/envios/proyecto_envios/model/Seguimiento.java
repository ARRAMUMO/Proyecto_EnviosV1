package com.envios.proyecto_envios.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Seguimiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seguimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idSeguimiento")
    private Integer idSeguimiento;

    @ManyToOne
    @JoinColumn(name = "idEnvio", nullable = false)
    private Envio envio;

    @ManyToOne
    @JoinColumn(name = "idEstado", nullable = false)
    private EstadoEnvio estado;

    @NotBlank
    @Column(name = "ubicacion", nullable = false, length = 200)
    private String ubicacion;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "fechaEvento")
    private LocalDateTime fechaEvento;

    @ManyToOne
    @JoinColumn(name = "creadoPor")
    private Administrador creadoPor;

    @PrePersist
    protected void onCreate() {
        if (fechaEvento == null) {
            fechaEvento = LocalDateTime.now();
        }
    }
}