package com.envios.proyecto_envios.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Mensajero")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mensajero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMensajero")
    private Integer idMensajero;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @Column(name = "licencia", length = 50)
    private String licencia;

    @Column(name = "tipoLicencia", length = 20)
    private String tipoLicencia;

    @Column(name = "fechaContratacion")
    private LocalDate fechaContratacion;

    @Column(name = "fechaVencimientoLicencia")
    private LocalDate fechaVencimientoLicencia;

    @Column(name = "salarioBase", precision = 10, scale = 2)
    private BigDecimal salarioBase = BigDecimal.ZERO;

    @Column(name = "activo")
    private Boolean activo = true;

    @Column(name = "calificacionPromedio", precision = 3, scale = 2)
    private BigDecimal calificacionPromedio = new BigDecimal("5.00");

    @Column(name = "totalEntregas")
    private Integer totalEntregas = 0;

    @JsonIgnore
    @OneToMany(mappedBy = "mensajero", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Envio> envios = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "mensajero", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Vehiculo> vehiculos = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "mensajero", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Calificacion> calificaciones = new ArrayList<>();

    public String getNombreCompleto() {
        return usuario != null ? usuario.getNombre() : "";
    }

    public boolean isLicenciaVencida() {
        return fechaVencimientoLicencia != null &&
                fechaVencimientoLicencia.isBefore(LocalDate.now());
    }

    public Integer getEnviosPendientes() {
        return envios != null ?
                (int) envios.stream()
                        .filter(e -> !e.isEntregado())
                        .count() : 0;
    }

    public void actualizarCalificacion() {
        if (calificaciones != null && !calificaciones.isEmpty()) {
            double promedio = calificaciones.stream()
                    .mapToInt(cal -> cal.getPuntuacion())
                    .average()
                    .orElse(5.0);
            this.calificacionPromedio = BigDecimal.valueOf(promedio);
        }
    }
}