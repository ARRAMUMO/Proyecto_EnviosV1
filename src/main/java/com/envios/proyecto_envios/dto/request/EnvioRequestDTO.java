package com.envios.proyecto_envios.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class EnvioRequestDTO {

    @NotBlank(message = "La dirección de origen es obligatoria")
    private String direccionOrigen;

    @NotBlank(message = "La dirección de destino es obligatoria")
    private String direccionDestino;

    private Integer idZonaOrigen;

    private Integer idZonaDestino;

    @NotNull(message = "El peso es obligatorio")
    private Float peso;

    private String dimensiones;

    private BigDecimal valorDeclarado = BigDecimal.ZERO;

    private String contenido;

    private String instruccionesEspeciales;

    @NotNull(message = "El ID del cliente es obligatorio")
    private Integer idCliente;

    private Integer idMensajero;

    private Integer idVehiculo;

    @NotNull(message = "El costo de envío es obligatorio")
    private BigDecimal costoEnvio;

    private BigDecimal costoAdicional = BigDecimal.ZERO;

    private BigDecimal seguro = BigDecimal.ZERO;
}