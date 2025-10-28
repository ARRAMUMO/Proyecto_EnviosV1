package com.envios.proyecto_envios.dto.response;

import lombok.Data;

@Data
public class EstadoPagoDTO {
    private Integer idEstado;
    private String nombre;
    private String descripcion;
    private String color;

    public EstadoPagoDTO(com.envios.proyecto_envios.model.EstadoPago estadoPago) {
        this.idEstado = estadoPago.getIdEstado();
        this.nombre = estadoPago.getNombre();
        this.descripcion = estadoPago.getDescripcion();
        this.color = estadoPago.getColor();
    }
}