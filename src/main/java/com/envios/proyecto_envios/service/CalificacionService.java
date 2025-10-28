package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.response.CalificacionDTO;
import com.envios.proyecto_envios.model.Calificacion;
import com.envios.proyecto_envios.repository.CalificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CalificacionService {

    @Autowired
    private CalificacionRepository calificacionRepository;

    @Autowired
    private MensajeroService mensajeroService;

    // Métodos existentes...
    public List<Calificacion> obtenerTodas() {
        return calificacionRepository.findAll();
    }

    public Optional<Calificacion> obtenerPorId(Integer id) {
        return calificacionRepository.findById(id);
    }

    public Optional<Calificacion> obtenerPorEnvio(Integer idEnvio) {
        return calificacionRepository.findByEnvioIdEnvio(idEnvio);
    }

    public List<Calificacion> obtenerPorMensajero(Integer idMensajero) {
        return calificacionRepository.findByMensajeroIdMensajero(idMensajero);
    }

    public List<Calificacion> obtenerPorCliente(Integer idCliente) {
        return calificacionRepository.findByClienteIdCliente(idCliente);
    }

    public Calificacion crear(Calificacion calificacion) {
        if (calificacionRepository.findByEnvioIdEnvio(calificacion.getEnvio().getIdEnvio()).isPresent()) {
            throw new RuntimeException("Ya existe una calificación para este envío");
        }

        Calificacion nuevaCalificacion = calificacionRepository.save(calificacion);
        mensajeroService.actualizarCalificacion(
                calificacion.getMensajero().getIdMensajero(),
                calificacion.getPuntuacion()
        );

        return nuevaCalificacion;
    }

    public List<Calificacion> obtenerCalificacionesAltas(Integer minPuntuacion) {
        return calificacionRepository.findByPuntuacionGreaterThanEqual(minPuntuacion);
    }

    public Double obtenerPromedioCalificacionMensajero(Integer idMensajero) {
        return calificacionRepository.findPromedioCalificacionByMensajero(idMensajero);
    }

    // NUEVOS MÉTODOS DTO
    public List<CalificacionDTO> obtenerTodasDTO() {
        return calificacionRepository.findAll().stream()
                .map(CalificacionDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<CalificacionDTO> obtenerPorIdDTO(Integer id) {
        return calificacionRepository.findById(id)
                .map(CalificacionDTO::new);
    }

    public List<CalificacionDTO> obtenerPorMensajeroDTO(Integer idMensajero) {
        return calificacionRepository.findByMensajeroIdMensajero(idMensajero).stream()
                .map(CalificacionDTO::new)
                .collect(Collectors.toList());
    }
}