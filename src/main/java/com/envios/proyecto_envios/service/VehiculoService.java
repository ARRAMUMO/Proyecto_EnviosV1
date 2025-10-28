package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.request.VehiculoRequestDTO;
import com.envios.proyecto_envios.dto.response.VehiculoDTO;
import com.envios.proyecto_envios.model.Vehiculo;
import com.envios.proyecto_envios.model.Mensajero;
import com.envios.proyecto_envios.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    // Métodos existentes...
    public List<Vehiculo> obtenerTodos() {
        return vehiculoRepository.findAll();
    }

    public List<Vehiculo> obtenerVehiculosActivos() {
        return vehiculoRepository.findVehiculosActivos();
    }

    public List<Vehiculo> obtenerVehiculosDisponibles() {
        return vehiculoRepository.findVehiculosDisponibles();
    }

    public List<Vehiculo> obtenerVehiculosConMantenimientoPendiente() {
        return vehiculoRepository.findVehiculosConMantenimientoPendiente();
    }

    public Optional<Vehiculo> obtenerPorId(Integer id) {
        return vehiculoRepository.findById(id);
    }

    public Optional<Vehiculo> obtenerPorPlaca(String placa) {
        return vehiculoRepository.findByPlaca(placa);
    }

    public Vehiculo crear(Vehiculo vehiculo) {
        if (vehiculoRepository.findByPlaca(vehiculo.getPlaca()).isPresent()) {
            throw new RuntimeException("La placa ya está registrada");
        }

        if (vehiculo.getEstado() == null) {
            vehiculo.setEstado("Disponible");
        }

        return vehiculoRepository.save(vehiculo);
    }

    public Vehiculo actualizar(Integer id, Vehiculo vehiculoActualizado) {
        return vehiculoRepository.findById(id)
                .map(vehiculo -> {
                    vehiculo.setTipoVehiculo(vehiculoActualizado.getTipoVehiculo());
                    vehiculo.setModelo(vehiculoActualizado.getModelo());
                    vehiculo.setMarca(vehiculoActualizado.getMarca());
                    vehiculo.setAño(vehiculoActualizado.getAño());
                    vehiculo.setColor(vehiculoActualizado.getColor());
                    vehiculo.setCapacidadCarga(vehiculoActualizado.getCapacidadCarga());
                    vehiculo.setConsumoCombustible(vehiculoActualizado.getConsumoCombustible());
                    vehiculo.setMensajero(vehiculoActualizado.getMensajero());
                    vehiculo.setEstado(vehiculoActualizado.getEstado());
                    vehiculo.setKilometraje(vehiculoActualizado.getKilometraje());
                    return vehiculoRepository.save(vehiculo);
                })
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }

    public void desactivarVehiculo(Integer id) {
        vehiculoRepository.findById(id).ifPresent(vehiculo -> {
            vehiculo.setActivo(false);
            vehiculoRepository.save(vehiculo);
        });
    }

    public Vehiculo programarMantenimiento(Integer id, LocalDate fechaMantenimiento) {
        return vehiculoRepository.findById(id)
                .map(vehiculo -> {
                    vehiculo.setFechaMantenimiento(fechaMantenimiento);
                    vehiculo.setEstado("Programado para mantenimiento");
                    return vehiculoRepository.save(vehiculo);
                })
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }

    public Vehiculo completarMantenimiento(Integer id, Double nuevoKilometraje) {
        return vehiculoRepository.findById(id)
                .map(vehiculo -> {
                    vehiculo.setFechaMantenimiento(LocalDate.now());
                    vehiculo.setEstado("Disponible");
                    if (nuevoKilometraje != null) {
                        vehiculo.setKilometraje(vehiculo.getKilometraje().add(vehiculo.getKilometraje().valueOf(nuevoKilometraje)));
                    }
                    return vehiculoRepository.save(vehiculo);
                })
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
    }

    public List<Vehiculo> obtenerPorTipo(String tipoVehiculo) {
        return vehiculoRepository.findByTipoVehiculo(tipoVehiculo);
    }

    public List<Vehiculo> obtenerPorMensajero(Integer idMensajero) {
        return vehiculoRepository.findByMensajeroIdMensajero(idMensajero);
    }

    // NUEVOS MÉTODOS DTO
    public List<VehiculoDTO> obtenerTodosDTO() {
        return vehiculoRepository.findAll().stream()
                .map(VehiculoDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<VehiculoDTO> obtenerPorIdDTO(Integer id) {
        return vehiculoRepository.findById(id)
                .map(VehiculoDTO::new);
    }

    public List<VehiculoDTO> obtenerVehiculosActivosDTO() {
        return vehiculoRepository.findVehiculosActivos().stream()
                .map(VehiculoDTO::new)
                .collect(Collectors.toList());
    }

    public Vehiculo crearVehiculoDesdeDTO(VehiculoRequestDTO vehiculoRequest) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setTipoVehiculo(vehiculoRequest.getTipoVehiculo());
        vehiculo.setModelo(vehiculoRequest.getModelo());
        vehiculo.setMarca(vehiculoRequest.getMarca());
        vehiculo.setPlaca(vehiculoRequest.getPlaca());
        vehiculo.setAño(vehiculoRequest.getAño());
        vehiculo.setColor(vehiculoRequest.getColor());
        vehiculo.setCapacidadCarga(vehiculoRequest.getCapacidadCarga());
        vehiculo.setConsumoCombustible(vehiculoRequest.getConsumoCombustible());
        vehiculo.setFechaMantenimiento(vehiculoRequest.getFechaMantenimiento());
        vehiculo.setEstado(vehiculoRequest.getEstado());
        vehiculo.setKilometraje(vehiculoRequest.getKilometraje());

        if (vehiculoRequest.getIdMensajero() != null) {
            Mensajero mensajero = new Mensajero();
            mensajero.setIdMensajero(vehiculoRequest.getIdMensajero());
            vehiculo.setMensajero(mensajero);
        }

        return crear(vehiculo);
    }
}