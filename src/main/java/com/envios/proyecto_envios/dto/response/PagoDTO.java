package com.envios.proyecto_envios.dto.response;


import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PagoDTO {
    private Integer idPago;
    private LocalDateTime fecha;
    private BigDecimal monto;
    private String metodoPagoNombre;
    private String estadoPagoNombre;
    private String estadoPagoColor;
    private String clienteNombre;
    private Integer idEnvio;
    private String codigoEnvio;
    private String referenciaPago;
    private String descripcion;
    private LocalDateTime fechaProcesamiento;
    private Integer intentos;

    public PagoDTO(com.envios.proyecto_envios.model.Pago pago) {
        this.idPago = pago.getIdPago();
        this.fecha = pago.getFecha();
        this.monto = pago.getMonto();
        this.referenciaPago = pago.getReferenciaPago();
        this.descripcion = pago.getDescripcion();
        this.fechaProcesamiento = pago.getFechaProcesamiento();
        this.intentos = pago.getIntentos();

        // Relaciones
        if (pago.getMetodoPago() != null) {
            this.metodoPagoNombre = pago.getMetodoPago().getNombre();
        }
        if (pago.getEstado() != null) {
            this.estadoPagoNombre = pago.getEstado().getNombre();
            this.estadoPagoColor = pago.getEstado().getColor();
        }
        if (pago.getCliente() != null && pago.getCliente().getUsuario() != null) {
            this.clienteNombre = pago.getCliente().getUsuario().getNombre();
        }
        if (pago.getEnvio() != null) {
            this.idEnvio = pago.getEnvio().getIdEnvio();
            this.codigoEnvio = pago.getEnvio().getCodigoEnvio();
        }
    }
}