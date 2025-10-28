package com.envios.proyecto_envios.dto.response;



import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ClienteDTO {
    private Integer idCliente;
    private String nombreCompleto;
    private String email;
    private String telefono;
    private String direccion;
    private String tipoDocumento;
    private String numeroDocumento;
    private java.sql.Date fechaNacimiento;
    private String preferencias;
    private LocalDateTime fechaRegistro;
    private Integer totalEnvios;
    private Integer enviosEntregados;

    public ClienteDTO(com.envios.proyecto_envios.model.Cliente cliente) {
        this.idCliente = cliente.getIdCliente();
        this.tipoDocumento = cliente.getTipoDocumento();
        this.numeroDocumento = cliente.getNumeroDocumento();
        this.fechaNacimiento = cliente.getFechaNacimiento();
        this.preferencias = cliente.getPreferencias();
        this.fechaRegistro = cliente.getFechaRegistro();
        this.totalEnvios = cliente.getTotalEnvios();
        this.enviosEntregados = cliente.getEnviosEntregados();

        // Datos del usuario
        if (cliente.getUsuario() != null) {
            this.nombreCompleto = cliente.getUsuario().getNombre();
            this.email = cliente.getUsuario().getCorreoElectronico();
            this.telefono = cliente.getUsuario().getTelefono();
            this.direccion = cliente.getUsuario().getDireccion();
        }
    }
}
