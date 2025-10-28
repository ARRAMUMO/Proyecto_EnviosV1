package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.response.EstadoEnvioDTO;
import com.envios.proyecto_envios.model.EstadoEnvio;
import com.envios.proyecto_envios.repository.EstadoEnvioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EstadoEnvioService {

    @Autowired
    private EstadoEnvioRepository estadoEnvioRepository;

    // Métodos existentes...
    public List<EstadoEnvio> obtenerTodos() {
        return estadoEnvioRepository.findAll();
    }

    public Optional<EstadoEnvio> obtenerPorId(Integer id) {
        return estadoEnvioRepository.findById(id);
    }

    public Optional<EstadoEnvio> obtenerPorNombre(String nombre) {
        return estadoEnvioRepository.findByNombre(nombre);
    }

    public Optional<EstadoEnvio> obtenerPorOrden(Integer orden) {
        return estadoEnvioRepository.findByOrden(orden);
    }

    public EstadoEnvio obtenerEstadoPendiente() {
        return estadoEnvioRepository.findByNombre("Pendiente")
                .orElseThrow(() -> new RuntimeException("Estado 'Pendiente' no encontrado"));
    }

    public EstadoEnvio obtenerEstadoEntregado() {
        return estadoEnvioRepository.findByNombre("Entregado")
                .orElseThrow(() -> new RuntimeException("Estado 'Entregado' no encontrado"));
    }

    // NUEVOS MÉTODOS DTO
    public List<EstadoEnvioDTO> obtenerTodosDTO() {
        return estadoEnvioRepository.findAll().stream()
                .map(EstadoEnvioDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<EstadoEnvioDTO> obtenerPorIdDTO(Integer id) {
        return estadoEnvioRepository.findById(id)
                .map(EstadoEnvioDTO::new);
    }
}