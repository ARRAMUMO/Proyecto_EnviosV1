package com.envios.proyecto_envios.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "Zona")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Zona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idZona")
    private Integer idZona;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "tarifaBase", precision = 10, scale = 2)
    private BigDecimal tarifaBase = BigDecimal.ZERO;

    @Column(name = "tiempoEstimadoHoras")
    private Integer tiempoEstimadoHoras;

    @Column(name = "activo")
    private Boolean activo = true;
}