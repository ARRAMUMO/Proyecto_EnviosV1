package com.envios.proyecto_envios.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idVehiculo")
    private Integer idVehiculo;

    @Column(name = "tipoVehiculo", nullable = false, length = 50)
    private String tipoVehiculo;

    @Column(name = "modelo", length = 50)
    private String modelo;

    @Column(name = "marca", length = 50)
    private String marca;

    @Column(name = "placa", unique = true, nullable = false, length = 20)
    private String placa;

    @Column(name = "año")
    private Integer año;

    @Column(name = "color", length = 30)
    private String color;

    @Column(name = "capacidadCarga")
    private Float capacidadCarga;

    @Column(name = "consumoCombustible")
    private Float consumoCombustible;

    @ManyToOne
    @JoinColumn(name = "idMensajero")
    private Mensajero mensajero;

    @Column(name = "activo")
    private Boolean activo = true;

    @Column(name = "fechaMantenimiento")
    private LocalDate fechaMantenimiento;

    @Column(name = "estado", length = 20)
    private String estado = "Disponible";

    @Column(name = "kilometraje", precision = 10, scale = 2)
    private BigDecimal kilometraje = BigDecimal.ZERO;
}