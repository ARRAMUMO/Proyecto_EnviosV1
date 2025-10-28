package com.envios.proyecto_envios.service;


import com.envios.proyecto_envios.dto.request.EnvioRequestDTO;
import com.envios.proyecto_envios.dto.response.EnvioDTO;
import com.envios.proyecto_envios.model.*;
import com.envios.proyecto_envios.repository.EnvioRepository;
import com.envios.proyecto_envios.repository.SeguimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class EnvioService {

    @Autowired
    private EnvioRepository envioRepository;

    @Autowired
    private SeguimientoRepository seguimientoRepository;

    @Autowired
    private EstadoEnvioService estadoEnvioService;

    // Métodos existentes...
    public List<Envio> obtenerTodos() {
        return envioRepository.findAll();
    }

    public Optional<Envio> obtenerPorId(Integer id) {
        return envioRepository.findById(id);
    }

    public Envio crearEnvio(Envio envio) {
        if (envio.getEstado() == null) {
            EstadoEnvio estadoPendiente = estadoEnvioService.obtenerPorNombre("Pendiente")
                    .orElseThrow(() -> new RuntimeException("Estado 'Pendiente' no encontrado"));
            envio.setEstado(estadoPendiente);
        }

        Envio nuevoEnvio = envioRepository.save(envio);
        crearSeguimientoInicial(nuevoEnvio);
        return nuevoEnvio;
    }

    private void crearSeguimientoInicial(Envio envio) {
        Seguimiento seguimiento = new Seguimiento();
        seguimiento.setEnvio(envio);
        seguimiento.setEstado(envio.getEstado());
        seguimiento.setUbicacion("Centro de distribución principal");
        seguimiento.setDescripcion("Envío creado y registrado en el sistema");
        seguimiento.setObservaciones("Esperando procesamiento inicial");
        seguimientoRepository.save(seguimiento);
    }

    public void actualizarEstadoEnvio(Integer idEnvio, Integer idNuevoEstado, String observaciones) {
        envioRepository.findById(idEnvio).ifPresent(envio -> {
            EstadoEnvio nuevoEstado = estadoEnvioService.obtenerPorId(idNuevoEstado)
                    .orElseThrow(() -> new RuntimeException("Estado no encontrado"));

            envio.setEstado(nuevoEstado);
            envioRepository.save(envio);

            Seguimiento seguimiento = new Seguimiento();
            seguimiento.setEnvio(envio);
            seguimiento.setEstado(nuevoEstado);
            seguimiento.setUbicacion(obtenerUbicacionPorEstado(nuevoEstado.getNombre()));
            seguimiento.setDescripcion("Cambio de estado: " + nuevoEstado.getNombre());
            seguimiento.setObservaciones(observaciones);
            seguimientoRepository.save(seguimiento);
        });
    }

    private String obtenerUbicacionPorEstado(String estado) {
        switch (estado) {
            case "Pendiente": return "Centro de distribución principal";
            case "En revisión": return "Área de verificación";
            case "En preparación": return "Bodega de empaque";
            case "Recogido": return "En ruta de recolección";
            case "En tránsito": return "En camino al destino";
            case "En centro distribución": return "Centro de distribución destino";
            case "En reparto": return "En reparto final";
            case "Entregado": return "Destino final";
            default: return "Centro de distribución";
        }
    }

    public List<Envio> obtenerEnviosPorCliente(Integer idCliente) {
        return envioRepository.findByClienteIdCliente(idCliente);
    }

    public List<Envio> obtenerEnviosPorEstado(Integer idEstado) {
        return envioRepository.findByEstado(idEstado);
    }

    // NUEVOS MÉTODOS DTO
    public List<EnvioDTO> obtenerTodosDTO() {
        return envioRepository.findAll().stream()
                .map(EnvioDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<EnvioDTO> obtenerPorIdDTO(Integer id) {
        return envioRepository.findById(id)
                .map(EnvioDTO::new);
    }

    public List<EnvioDTO> obtenerEnviosPorClienteDTO(Integer idCliente) {
        return envioRepository.findByClienteIdCliente(idCliente).stream()
                .map(EnvioDTO::new)
                .collect(Collectors.toList());
    }

    public Envio crearEnvioDesdeDTO(EnvioRequestDTO envioRequest) {
        Envio envio = new Envio();
        envio.setDireccionOrigen(envioRequest.getDireccionOrigen());
        envio.setDireccionDestino(envioRequest.getDireccionDestino());
        envio.setPeso(envioRequest.getPeso());
        envio.setDimensiones(envioRequest.getDimensiones());
        envio.setValorDeclarado(envioRequest.getValorDeclarado());
        envio.setContenido(envioRequest.getContenido());
        envio.setInstruccionesEspeciales(envioRequest.getInstruccionesEspeciales());
        envio.setCostoEnvio(envioRequest.getCostoEnvio());
        envio.setCostoAdicional(envioRequest.getCostoAdicional());
        envio.setSeguro(envioRequest.getSeguro());

        // Establecer relaciones
        Cliente cliente = new Cliente();
        cliente.setIdCliente(envioRequest.getIdCliente());
        envio.setCliente(cliente);

        if (envioRequest.getIdZonaOrigen() != null) {
            Zona zonaOrigen = new Zona();
            zonaOrigen.setIdZona(envioRequest.getIdZonaOrigen());
            envio.setZonaOrigen(zonaOrigen);
        }

        if (envioRequest.getIdZonaDestino() != null) {
            Zona zonaDestino = new Zona();
            zonaDestino.setIdZona(envioRequest.getIdZonaDestino());
            envio.setZonaDestino(zonaDestino);
        }

        if (envioRequest.getIdMensajero() != null) {
            Mensajero mensajero = new Mensajero();
            mensajero.setIdMensajero(envioRequest.getIdMensajero());
            envio.setMensajero(mensajero);
        }

        if (envioRequest.getIdVehiculo() != null) {
            Vehiculo vehiculo = new Vehiculo();
            vehiculo.setIdVehiculo(envioRequest.getIdVehiculo());
            envio.setVehiculo(vehiculo);
        }

        return crearEnvio(envio);
    }
}