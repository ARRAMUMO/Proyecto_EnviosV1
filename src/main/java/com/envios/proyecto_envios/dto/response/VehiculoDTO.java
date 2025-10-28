package com.envios.proyecto_envios.dto.response;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class VehiculoDTO {
    private Integer idVehiculo;
    private String tipoVehiculo;
    private String modelo;
    private String marca;
    private String placa;
    private Integer año;
    private String color;
    private Float capacidadCarga;
    private Float consumoCombustible;
    private String mensajeroNombre;
    private Boolean activo;
    private LocalDate fechaMantenimiento;
    private String estado;
    private BigDecimal kilometraje;
    private Boolean necesitaMantenimiento;

    public VehiculoDTO(com.envios.proyecto_envios.model.Vehiculo vehiculo) {
        this.idVehiculo = vehiculo.getIdVehiculo();
        this.tipoVehiculo = vehiculo.getTipoVehiculo();
        this.modelo = vehiculo.getModelo();
        this.marca = vehiculo.getMarca();
        this.placa = vehiculo.getPlaca();
        this.año = vehiculo.getAño();
        this.color = vehiculo.getColor();
        this.capacidadCarga = vehiculo.getCapacidadCarga();
        this.consumoCombustible = vehiculo.getConsumoCombustible();
        this.activo = vehiculo.getActivo();
        this.fechaMantenimiento = vehiculo.getFechaMantenimiento();
        this.estado = vehiculo.getEstado();
        this.kilometraje = vehiculo.getKilometraje();
        this.necesitaMantenimiento = vehiculo.getFechaMantenimiento() != null &&
                vehiculo.getFechaMantenimiento().isBefore(LocalDate.now());

        // Datos del mensajero
        if (vehiculo.getMensajero() != null && vehiculo.getMensajero().getUsuario() != null) {
            this.mensajeroNombre = vehiculo.getMensajero().getUsuario().getNombre();
        }
    }
}
