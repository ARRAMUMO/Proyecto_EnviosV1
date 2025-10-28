package com.envios.proyecto_envios.dto.response;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AdministradorDTO {
    private Integer idAdministrador;
    private String nombreCompleto;
    private String email;
    private String telefono;
    private Integer nivelAcceso;
    private String departamento;
    private LocalDateTime fechaRegistro;
    private LocalDateTime ultimoAcceso;
    private Boolean activo;

    public AdministradorDTO(com.envios.proyecto_envios.model.Administrador administrador) {
        this.idAdministrador = administrador.getIdAdministrador();
        this.nivelAcceso = administrador.getNivelAcceso();
        this.departamento = administrador.getDepartamento();
        this.fechaRegistro = administrador.getFechaRegistro();
        this.ultimoAcceso = administrador.getUltimoAcceso();
        this.activo = administrador.getActivo();

        // Datos del usuario
        if (administrador.getUsuario() != null) {
            this.nombreCompleto = administrador.getUsuario().getNombre();
            this.email = administrador.getUsuario().getCorreoElectronico();
            this.telefono = administrador.getUsuario().getTelefono();
        }
    }
}
