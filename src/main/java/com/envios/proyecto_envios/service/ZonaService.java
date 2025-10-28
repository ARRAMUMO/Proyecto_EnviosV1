package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.response.ZonaDTO;
import com.envios.proyecto_envios.model.Zona;
import com.envios.proyecto_envios.repository.ZonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ZonaService {

    @Autowired
    private ZonaRepository zonaRepository;

    // Métodos existentes...
    public List<Zona> obtenerTodas() {
        return zonaRepository.findAll();
    }

    public List<Zona> obtenerZonasActivas() {
        return zonaRepository.findByActivoTrue();
    }

    public Optional<Zona> obtenerPorId(Integer id) {
        return zonaRepository.findById(id);
    }

    public Optional<Zona> obtenerPorNombre(String nombre) {
        return zonaRepository.findByNombre(nombre);
    }

    public Zona crear(Zona zona) {
        if (zonaRepository.findByNombre(zona.getNombre()).isPresent()) {
            throw new RuntimeException("El nombre de zona ya existe");
        }
        return zonaRepository.save(zona);
    }

    public Zona actualizar(Integer id, Zona zonaActualizada) {
        return zonaRepository.findById(id)
                .map(zona -> {
                    zona.setNombre(zonaActualizada.getNombre());
                    zona.setDescripcion(zonaActualizada.getDescripcion());
                    zona.setTarifaBase(zonaActualizada.getTarifaBase());
                    zona.setTiempoEstimadoHoras(zonaActualizada.getTiempoEstimadoHoras());
                    zona.setActivo(zonaActualizada.getActivo());
                    return zonaRepository.save(zona);
                })
                .orElseThrow(() -> new RuntimeException("Zona no encontrada"));
    }

    public void desactivarZona(Integer id) {
        zonaRepository.findById(id).ifPresent(zona -> {
            zona.setActivo(false);
            zonaRepository.save(zona);
        });
    }

    // NUEVOS MÉTODOS DTO
    public List<ZonaDTO> obtenerTodasDTO() {
        return zonaRepository.findAll().stream()
                .map(ZonaDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<ZonaDTO> obtenerPorIdDTO(Integer id) {
        return zonaRepository.findById(id)
                .map(ZonaDTO::new);
    }

    public List<ZonaDTO> obtenerZonasActivasDTO() {
        return zonaRepository.findByActivoTrue().stream()
                .map(ZonaDTO::new)
                .collect(Collectors.toList());
    }
}