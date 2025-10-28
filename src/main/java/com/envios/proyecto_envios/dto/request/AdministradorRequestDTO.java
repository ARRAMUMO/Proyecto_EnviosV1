package com.envios.proyecto_envios.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdministradorRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String direccion;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Email inválido")
    private String correoElectronico;

    private String telefono;

    private Integer nivelAcceso = 1;

    private String departamento;
}