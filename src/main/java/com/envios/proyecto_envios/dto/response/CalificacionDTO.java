package com.envios.proyecto_envios.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CalificacionDTO {
    private Integer idCalificacion;
    private Integer idEnvio;
    private String codigoEnvio;
    private String clienteNombre;
    private String mensajeroNombre;
    private Integer puntuacion;
    private String comentario;
    private LocalDateTime fechaCalificacion;

    public CalificacionDTO(com.envios.proyecto_envios.model.Calificacion calificacion) {
        this.idCalificacion = calificacion.getIdCalificacion();
        this.puntuacion = calificacion.getPuntuacion();
        this.comentario = calificacion.getComentario();
        this.fechaCalificacion = calificacion.getFechaCalificacion();

        // Relaciones
        if (calificacion.getEnvio() != null) {
            this.idEnvio = calificacion.getEnvio().getIdEnvio();
            this.codigoEnvio = calificacion.getEnvio().getCodigoEnvio();
        }
        if (calificacion.getCliente() != null && calificacion.getCliente().getUsuario() != null) {
            this.clienteNombre = calificacion.getCliente().getUsuario().getNombre();
        }
        if (calificacion.getMensajero() != null && calificacion.getMensajero().getUsuario() != null) {
            this.mensajeroNombre = calificacion.getMensajero().getUsuario().getNombre();
        }
    }
}