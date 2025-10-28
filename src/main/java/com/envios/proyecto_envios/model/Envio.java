package com.envios.proyecto_envios.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Envio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEnvio")
    private Integer idEnvio;

    @NotBlank
    @Column(name = "codigoEnvio", unique = true, nullable = false, length = 50)
    private String codigoEnvio;

    @NotBlank
    @Column(name = "direccionOrigen", nullable = false, length = 200)
    private String direccionOrigen;

    @NotBlank
    @Column(name = "direccionDestino", nullable = false, length = 200)
    private String direccionDestino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idZonaOrigen")
    private Zona zonaOrigen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idZonaDestino")
    private Zona zonaDestino;

    @NotNull
    @Column(name = "peso", nullable = false)
    private Float peso;

    @Column(name = "dimensiones", length = 100)
    private String dimensiones;

    @Column(name = "valorDeclarado", precision = 10, scale = 2)
    private BigDecimal valorDeclarado = BigDecimal.ZERO;

    @Column(name = "contenido", columnDefinition = "TEXT")
    private String contenido;

    @Column(name = "instruccionesEspeciales", columnDefinition = "TEXT")
    private String instruccionesEspeciales;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEstado")
    private EstadoEnvio estado;

    @Column(name = "fechaCreacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fechaRecogidaEstimada")
    private LocalDateTime fechaRecogidaEstimada;

    @Column(name = "fechaEntregaEstimada")
    private LocalDateTime fechaEntregaEstimada;

    @Column(name = "fechaEntregaReal")
    private LocalDateTime fechaEntregaReal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMensajero")
    private Mensajero mensajero;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idVehiculo")
    private Vehiculo vehiculo;

    @NotNull
    @Column(name = "costoEnvio", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoEnvio = BigDecimal.ZERO;

    @Column(name = "costoAdicional", precision = 10, scale = 2)
    private BigDecimal costoAdicional = BigDecimal.ZERO;

    @Column(name = "seguro", precision = 10, scale = 2)
    private BigDecimal seguro = BigDecimal.ZERO;

    @Column(name = "total", precision = 10, scale = 2, insertable = false, updatable = false)
    private BigDecimal total;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creadoPor")
    private Administrador creadoPor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "actualizadoPor")
    private Administrador actualizadoPor;

    @Column(name = "fechaActualizacion")
    private LocalDateTime fechaActualizacion;

    @JsonIgnore
    @OneToMany(mappedBy = "envio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Seguimiento> seguimientos = new ArrayList<>();

    @JsonIgnore
    @OneToOne(mappedBy = "envio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Pago pago;

    @JsonIgnore
    @OneToOne(mappedBy = "envio", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Calificacion calificacion;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
        if (codigoEnvio == null || codigoEnvio.isEmpty()) {
            codigoEnvio = "ENV-" + System.currentTimeMillis();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    public BigDecimal calcularTotal() {
        return costoEnvio.add(costoAdicional).add(seguro);
    }

    public boolean isEntregado() {
        return estado != null && "Entregado".equals(estado.getNombre());
    }
}