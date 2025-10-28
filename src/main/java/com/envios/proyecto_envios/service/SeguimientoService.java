package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.response.SeguimientoDTO;
import com.envios.proyecto_envios.model.Seguimiento;
import com.envios.proyecto_envios.repository.SeguimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class SeguimientoService {

    @Autowired
    private SeguimientoRepository seguimientoRepository;

    // Métodos existentes...
    public List<Seguimiento> obtenerTodos() {
        return seguimientoRepository.findAll();
    }

    public Optional<Seguimiento> obtenerPorId(Integer id) {
        return seguimientoRepository.findById(id);
    }

    public List<Seguimiento> obtenerPorEnvio(Integer idEnvio) {
        return seguimientoRepository.findByEnvioIdEnvio(idEnvio);
    }

    public Optional<Seguimiento> obtenerUltimoPorEnvio(Integer idEnvio) {
        List<Seguimiento> seguimientos = seguimientoRepository.findUltimoSeguimientoByEnvio(idEnvio);
        return seguimientos.isEmpty() ? Optional.empty() : Optional.of(seguimientos.get(0));
    }

    public List<Seguimiento> obtenerPorEstado(Integer idEstado) {
        return seguimientoRepository.findByEstadoIdEstado(idEstado);
    }

    public Seguimiento crear(Seguimiento seguimiento) {
        return seguimientoRepository.save(seguimiento);
    }

    public List<Seguimiento> obtenerHistorialCompletoEnvio(Integer idEnvio) {
        return seguimientoRepository.findByEnvioIdEnvio(idEnvio);
    }

    // NUEVOS MÉTODOS DTO
    public List<SeguimientoDTO> obtenerTodosDTO() {
        return seguimientoRepository.findAll().stream()
                .map(SeguimientoDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<SeguimientoDTO> obtenerPorIdDTO(Integer id) {
        return seguimientoRepository.findById(id)
                .map(SeguimientoDTO::new);
    }

    public List<SeguimientoDTO> obtenerPorEnvioDTO(Integer idEnvio) {
        return seguimientoRepository.findByEnvioIdEnvio(idEnvio).stream()
                .map(SeguimientoDTO::new)
                .collect(Collectors.toList());
    }
}