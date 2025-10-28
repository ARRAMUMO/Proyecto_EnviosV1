package com.envios.proyecto_envios.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MensajeroRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String direccion;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Email inválido")
    private String correoElectronico;

    private String telefono;

    private String licencia;

    private String tipoLicencia;

    private LocalDate fechaContratacion;

    private LocalDate fechaVencimientoLicencia;

    private BigDecimal salarioBase = BigDecimal.ZERO;
}