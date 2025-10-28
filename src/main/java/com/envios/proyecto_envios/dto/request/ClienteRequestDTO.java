package com.envios.proyecto_envios.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String direccion;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Email inválido")
    private String correoElectronico;

    private String telefono;

    private String tipoDocumento = "CC";

    private String numeroDocumento;

    private java.sql.Date fechaNacimiento;

    private String preferencias;
}
