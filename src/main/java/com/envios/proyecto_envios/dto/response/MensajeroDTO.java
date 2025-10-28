package com.envios.proyecto_envios.dto.response;


import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MensajeroDTO {
    private Integer idMensajero;
    private String nombreCompleto;
    private String email;
    private String telefono;
    private String licencia;
    private String tipoLicencia;
    private LocalDate fechaContratacion;
    private LocalDate fechaVencimientoLicencia;
    private BigDecimal salarioBase;
    private Boolean activo;
    private BigDecimal calificacionPromedio;
    private Integer totalEntregas;
    private Integer enviosPendientes;
    private Boolean licenciaVencida;

    public MensajeroDTO(com.envios.proyecto_envios.model.Mensajero mensajero) {
        this.idMensajero = mensajero.getIdMensajero();
        this.licencia = mensajero.getLicencia();
        this.tipoLicencia = mensajero.getTipoLicencia();
        this.fechaContratacion = mensajero.getFechaContratacion();
        this.fechaVencimientoLicencia = mensajero.getFechaVencimientoLicencia();
        this.salarioBase = mensajero.getSalarioBase();
        this.activo = mensajero.getActivo();
        this.calificacionPromedio = mensajero.getCalificacionPromedio();
        this.totalEntregas = mensajero.getTotalEntregas();
        this.enviosPendientes = mensajero.getEnviosPendientes();
        this.licenciaVencida = mensajero.isLicenciaVencida();

        // Datos del usuario
        if (mensajero.getUsuario() != null) {
            this.nombreCompleto = mensajero.getUsuario().getNombre();
            this.email = mensajero.getUsuario().getCorreoElectronico();
            this.telefono = mensajero.getUsuario().getTelefono();
        }
    }
}
