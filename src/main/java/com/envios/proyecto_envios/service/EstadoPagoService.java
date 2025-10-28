package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.response.EstadoPagoDTO;
import com.envios.proyecto_envios.model.EstadoPago;
import com.envios.proyecto_envios.repository.EstadoPagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstadoPagoService {

    @Autowired
    private EstadoPagoRepository estadoPagoRepository;

    // Métodos existentes...
    public List<EstadoPago> obtenerTodos() {
        return estadoPagoRepository.findAll();
    }

    public Optional<EstadoPago> obtenerPorId(Integer id) {
        return estadoPagoRepository.findById(id);
    }

    public EstadoPago obtenerPorNombre(String nombre) {
        return estadoPagoRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Estado de pago '" + nombre + "' no encontrado"));
    }

    public EstadoPago obtenerEstadoPendiente() {
        return obtenerPorNombre("Pendiente");
    }

    public EstadoPago obtenerEstadoCompletado() {
        return obtenerPorNombre("Completado");
    }

    // NUEVOS MÉTODOS DTO
    public List<EstadoPagoDTO> obtenerTodosDTO() {
        return estadoPagoRepository.findAll().stream()
                .map(EstadoPagoDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<EstadoPagoDTO> obtenerPorIdDTO(Integer id) {
        return estadoPagoRepository.findById(id)
                .map(EstadoPagoDTO::new);
    }
}