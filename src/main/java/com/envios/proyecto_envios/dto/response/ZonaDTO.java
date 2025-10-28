package com.envios.proyecto_envios.dto.response;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ZonaDTO {
    private Integer idZona;
    private String nombre;
    private String descripcion;
    private BigDecimal tarifaBase;
    private Integer tiempoEstimadoHoras;
    private Boolean activo;

    public ZonaDTO(com.envios.proyecto_envios.model.Zona zona) {
        this.idZona = zona.getIdZona();
        this.nombre = zona.getNombre();
        this.descripcion = zona.getDescripcion();
        this.tarifaBase = zona.getTarifaBase();
        this.tiempoEstimadoHoras = zona.getTiempoEstimadoHoras();
        this.activo = zona.getActivo();
    }
}
