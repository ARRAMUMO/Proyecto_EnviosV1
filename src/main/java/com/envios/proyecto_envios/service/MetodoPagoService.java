package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.response.MetodoPagoDTO;
import com.envios.proyecto_envios.model.MetodoPago;
import com.envios.proyecto_envios.repository.MetodoPagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MetodoPagoService {

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    // Métodos existentes...
    public List<MetodoPago> obtenerTodos() {
        return metodoPagoRepository.findAll();
    }

    public List<MetodoPago> obtenerActivos() {
        return metodoPagoRepository.findByActivoTrue();
    }

    public Optional<MetodoPago> obtenerPorId(Integer id) {
        return metodoPagoRepository.findById(id);
    }

    public Optional<MetodoPago> obtenerPorNombre(String nombre) {
        return metodoPagoRepository.findByNombre(nombre);
    }

    // NUEVOS MÉTODOS DTO
    public List<MetodoPagoDTO> obtenerTodosDTO() {
        return metodoPagoRepository.findAll().stream()
                .map(MetodoPagoDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<MetodoPagoDTO> obtenerPorIdDTO(Integer id) {
        return metodoPagoRepository.findById(id)
                .map(MetodoPagoDTO::new);
    }

    public List<MetodoPagoDTO> obtenerActivosDTO() {
        return metodoPagoRepository.findByActivoTrue().stream()
                .map(MetodoPagoDTO::new)
                .collect(Collectors.toList());
    }
}