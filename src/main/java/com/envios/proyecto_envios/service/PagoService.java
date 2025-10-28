package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.request.PagoRequestDTO;
import com.envios.proyecto_envios.dto.response.PagoDTO;
import com.envios.proyecto_envios.model.*;
import com.envios.proyecto_envios.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    @Autowired
    private EstadoPagoService estadoPagoService;

    @Autowired
    private MetodoPagoService metodoPagoService;

    // Métodos existentes...
    public List<Pago> obtenerTodos() {
        return pagoRepository.findAll();
    }

    public Optional<Pago> obtenerPorId(Integer id) {
        return pagoRepository.findById(id);
    }

    public Pago crearPago(Pago pago) {
        if (pago.getEstado() == null) {
            EstadoPago estadoPendiente = estadoPagoService.obtenerPorNombre("Pendiente");
            pago.setEstado(estadoPendiente);
        }

        if (pago.getReferenciaPago() == null || pago.getReferenciaPago().isEmpty()) {
            pago.setReferenciaPago("PAY-" + System.currentTimeMillis());
        }

        return pagoRepository.save(pago);
    }

    public Pago procesarPago(Integer idPago) {
        return pagoRepository.findById(idPago)
                .map(pago -> {
                    EstadoPago estadoCompletado = estadoPagoService.obtenerPorNombre("Completado");
                    pago.setEstado(estadoCompletado);
                    pago.setFechaProcesamiento(LocalDateTime.now());
                    return pagoRepository.save(pago);
                })
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));
    }

    public Pago marcarPagoFallido(Integer idPago, String motivo) {
        return pagoRepository.findById(idPago)
                .map(pago -> {
                    EstadoPago estadoFallido = estadoPagoService.obtenerPorNombre("Fallido");
                    pago.setEstado(estadoFallido);
                    pago.setIntentos(pago.getIntentos() + 1);
                    pago.setDescripcion((pago.getDescripcion() != null ? pago.getDescripcion() + ". " : "") +
                            "Fallido: " + motivo);
                    return pagoRepository.save(pago);
                })
                .orElseThrow(() -> new RuntimeException("Pago no encontrado"));
    }

    public List<Pago> obtenerPagosPorCliente(Integer idCliente) {
        return pagoRepository.findByClienteIdCliente(idCliente);
    }

    public List<Pago> obtenerPagosPorEstado(String estado) {
        return pagoRepository.findByEstadoNombre(estado);
    }

    public Optional<Pago> obtenerPagoPorEnvio(Integer idEnvio) {
        return pagoRepository.findAll().stream()
                .filter(pago -> pago.getEnvio().getIdEnvio().equals(idEnvio))
                .findFirst();
    }

    // NUEVOS MÉTODOS DTO
    public List<PagoDTO> obtenerTodosDTO() {
        return pagoRepository.findAll().stream()
                .map(PagoDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<PagoDTO> obtenerPorIdDTO(Integer id) {
        return pagoRepository.findById(id)
                .map(PagoDTO::new);
    }

    public Pago crearPagoDesdeDTO(PagoRequestDTO pagoRequest) {
        Pago pago = new Pago();
        pago.setMonto(pagoRequest.getMonto());
        pago.setReferenciaPago(pagoRequest.getReferenciaPago());
        pago.setDescripcion(pagoRequest.getDescripcion());

        // Establecer relaciones
        MetodoPago metodoPago = new MetodoPago();
        metodoPago.setIdMetodo(pagoRequest.getIdMetodo());
        pago.setMetodoPago(metodoPago);

        Cliente cliente = new Cliente();
        cliente.setIdCliente(pagoRequest.getIdCliente());
        pago.setCliente(cliente);

        Envio envio = new Envio();
        envio.setIdEnvio(pagoRequest.getIdEnvio());
        pago.setEnvio(envio);

        return crearPago(pago);
    }
}