package com.envios.proyecto_envios.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UsuarioDTO {
    private Integer idUsuario;
    private String nombre;
    private String direccion;
    private String correoElectronico;
    private String telefono;
    private LocalDateTime fechaRegistro;
    private Boolean activo;

    public UsuarioDTO(com.envios.proyecto_envios.model.Usuario usuario) {
        this.idUsuario = usuario.getIdUsuario();
        this.nombre = usuario.getNombre();
        this.direccion = usuario.getDireccion();
        this.correoElectronico = usuario.getCorreoElectronico();
        this.telefono = usuario.getTelefono();
        this.fechaRegistro = usuario.getFechaRegistro();
        this.activo = usuario.getActivo();
    }
}
