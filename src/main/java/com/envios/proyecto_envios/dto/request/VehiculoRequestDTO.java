package com.envios.proyecto_envios.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class VehiculoRequestDTO {

    @NotBlank(message = "El tipo de vehículo es obligatorio")
    private String tipoVehiculo;

    private String modelo;

    private String marca;

    @NotBlank(message = "La placa es obligatoria")
    private String placa;

    private Integer año;

    private String color;

    private Float capacidadCarga;

    private Float consumoCombustible;

    private Integer idMensajero;

    private LocalDate fechaMantenimiento;

    private String estado = "Disponible";

    private BigDecimal kilometraje = BigDecimal.ZERO;
}