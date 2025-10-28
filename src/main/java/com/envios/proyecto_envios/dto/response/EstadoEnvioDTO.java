package com.envios.proyecto_envios.dto.response;


import lombok.Data;

@Data
public class EstadoEnvioDTO {
    private Integer idEstado;
    private String nombre;
    private String descripcion;
    private Integer orden;
    private String color;

    public EstadoEnvioDTO(com.envios.proyecto_envios.model.EstadoEnvio estadoEnvio) {
        this.idEstado = estadoEnvio.getIdEstado();
        this.nombre = estadoEnvio.getNombre();
        this.descripcion = estadoEnvio.getDescripcion();
        this.orden = estadoEnvio.getOrden();
        this.color = estadoEnvio.getColor();
    }
}