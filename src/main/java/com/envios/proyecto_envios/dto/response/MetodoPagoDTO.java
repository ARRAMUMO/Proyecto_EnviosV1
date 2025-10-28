package com.envios.proyecto_envios.dto.response;

import lombok.Data;

@Data
public class MetodoPagoDTO {
    private Integer idMetodo;
    private String nombre;
    private String descripcion;
    private Boolean activo;

    public MetodoPagoDTO(com.envios.proyecto_envios.model.MetodoPago metodoPago) {
        this.idMetodo = metodoPago.getIdMetodo();
        this.nombre = metodoPago.getNombre();
        this.descripcion = metodoPago.getDescripcion();
        this.activo = metodoPago.getActivo();
    }
}