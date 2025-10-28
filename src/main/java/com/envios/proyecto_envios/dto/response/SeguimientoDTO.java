package com.envios.proyecto_envios.dto.response;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SeguimientoDTO {
    private Integer idSeguimiento;
    private Integer idEnvio;
    private String codigoEnvio;
    private String estadoNombre;
    private String estadoColor;
    private String ubicacion;
    private String descripcion;
    private String observaciones;
    private LocalDateTime fechaEvento;
    private String creadoPorNombre;

    public SeguimientoDTO(com.envios.proyecto_envios.model.Seguimiento seguimiento) {
        this.idSeguimiento = seguimiento.getIdSeguimiento();
        this.ubicacion = seguimiento.getUbicacion();
        this.descripcion = seguimiento.getDescripcion();
        this.observaciones = seguimiento.getObservaciones();
        this.fechaEvento = seguimiento.getFechaEvento();

        // Relaciones
        if (seguimiento.getEnvio() != null) {
            this.idEnvio = seguimiento.getEnvio().getIdEnvio();
            this.codigoEnvio = seguimiento.getEnvio().getCodigoEnvio();
        }
        if (seguimiento.getEstado() != null) {
            this.estadoNombre = seguimiento.getEstado().getNombre();
            this.estadoColor = seguimiento.getEstado().getColor();
        }
        if (seguimiento.getCreadoPor() != null && seguimiento.getCreadoPor().getUsuario() != null) {
            this.creadoPorNombre = seguimiento.getCreadoPor().getUsuario().getNombre();
        }
    }
}