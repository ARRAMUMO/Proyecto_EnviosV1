package com.envios.proyecto_envios.dto.response;


import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EnvioDTO {
    private Integer idEnvio;
    private String codigoEnvio;
    private String direccionOrigen;
    private String direccionDestino;
    private String zonaOrigenNombre;
    private String zonaDestinoNombre;
    private Float peso;
    private String dimensiones;
    private BigDecimal valorDeclarado;
    private String contenido;
    private String instruccionesEspeciales;
    private String estadoNombre;
    private String estadoColor;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaRecogidaEstimada;
    private LocalDateTime fechaEntregaEstimada;
    private LocalDateTime fechaEntregaReal;
    private String clienteNombre;
    private String clienteEmail;
    private String mensajeroNombre;
    private String vehiculoPlaca;
    private String vehiculoTipo;
    private BigDecimal costoEnvio;
    private BigDecimal costoAdicional;
    private BigDecimal seguro;
    private BigDecimal total;
    private Boolean entregado;

    public EnvioDTO(com.envios.proyecto_envios.model.Envio envio) {
        this.idEnvio = envio.getIdEnvio();
        this.codigoEnvio = envio.getCodigoEnvio();
        this.direccionOrigen = envio.getDireccionOrigen();
        this.direccionDestino = envio.getDireccionDestino();
        this.peso = envio.getPeso();
        this.dimensiones = envio.getDimensiones();
        this.valorDeclarado = envio.getValorDeclarado();
        this.contenido = envio.getContenido();
        this.instruccionesEspeciales = envio.getInstruccionesEspeciales();
        this.fechaCreacion = envio.getFechaCreacion();
        this.fechaRecogidaEstimada = envio.getFechaRecogidaEstimada();
        this.fechaEntregaEstimada = envio.getFechaEntregaEstimada();
        this.fechaEntregaReal = envio.getFechaEntregaReal();
        this.costoEnvio = envio.getCostoEnvio();
        this.costoAdicional = envio.getCostoAdicional();
        this.seguro = envio.getSeguro();
        this.total = envio.calcularTotal();
        this.entregado = envio.isEntregado();

        // Campos de relaciones
        if (envio.getZonaOrigen() != null) {
            this.zonaOrigenNombre = envio.getZonaOrigen().getNombre();
        }
        if (envio.getZonaDestino() != null) {
            this.zonaDestinoNombre = envio.getZonaDestino().getNombre();
        }
        if (envio.getEstado() != null) {
            this.estadoNombre = envio.getEstado().getNombre();
            this.estadoColor = envio.getEstado().getColor();
        }
        if (envio.getCliente() != null && envio.getCliente().getUsuario() != null) {
            this.clienteNombre = envio.getCliente().getUsuario().getNombre();
            this.clienteEmail = envio.getCliente().getUsuario().getCorreoElectronico();
        }
        if (envio.getMensajero() != null && envio.getMensajero().getUsuario() != null) {
            this.mensajeroNombre = envio.getMensajero().getUsuario().getNombre();
        }
        if (envio.getVehiculo() != null) {
            this.vehiculoPlaca = envio.getVehiculo().getPlaca();
            this.vehiculoTipo = envio.getVehiculo().getTipoVehiculo();
        }
    }
}