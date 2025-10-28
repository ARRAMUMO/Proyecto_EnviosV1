package com.envios.proyecto_envios.dto.request;


import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PagoRequestDTO {

    @NotNull(message = "El monto es obligatorio")
    private BigDecimal monto;

    @NotNull(message = "El método de pago es obligatorio")
    private Integer idMetodo;

    @NotNull(message = "El cliente es obligatorio")
    private Integer idCliente;

    @NotNull(message = "El envío es obligatorio")
    private Integer idEnvio;

    private String referenciaPago;

    private String descripcion;
}