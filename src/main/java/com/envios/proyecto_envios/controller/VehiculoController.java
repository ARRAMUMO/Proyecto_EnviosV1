package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.request.VehiculoRequestDTO;
import com.envios.proyecto_envios.dto.response.VehiculoDTO;
import com.envios.proyecto_envios.model.Vehiculo;
import com.envios.proyecto_envios.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> obtenerTodos() {
        return ResponseEntity.ok(vehiculoService.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Vehiculo>> obtenerActivos() {
        return ResponseEntity.ok(vehiculoService.obtenerVehiculosActivos());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Vehiculo>> obtenerDisponibles() {
        return ResponseEntity.ok(vehiculoService.obtenerVehiculosDisponibles());
    }

    @GetMapping("/mantenimiento-pendiente")
    public ResponseEntity<List<Vehiculo>> obtenerConMantenimientoPendiente() {
        return ResponseEntity.ok(vehiculoService.obtenerVehiculosConMantenimientoPendiente());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Integer id) {
        return vehiculoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/placa/{placa}")
    public ResponseEntity<Vehiculo> obtenerPorPlaca(@PathVariable String placa) {
        return vehiculoService.obtenerPorPlaca(placa)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vehiculo> crear(@Valid @RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo nuevoVehiculo = vehiculoService.crear(vehiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVehiculo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Integer id, @Valid @RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo vehiculoActualizado = vehiculoService.actualizar(id, vehiculo);
            return ResponseEntity.ok(vehiculoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        vehiculoService.desactivarVehiculo(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/programar-mantenimiento")
    public ResponseEntity<Vehiculo> programarMantenimiento(
            @PathVariable Integer id,
            @RequestBody Map<String, String> request) {

        LocalDate fechaMantenimiento = LocalDate.parse(request.get("fechaMantenimiento"));
        return ResponseEntity.ok(vehiculoService.programarMantenimiento(id, fechaMantenimiento));
    }

    @PatchMapping("/{id}/completar-mantenimiento")
    public ResponseEntity<Vehiculo> completarMantenimiento(
            @PathVariable Integer id,
            @RequestBody Map<String, Double> request) {

        Double nuevoKilometraje = request.get("nuevoKilometraje");
        return ResponseEntity.ok(vehiculoService.completarMantenimiento(id, nuevoKilometraje));
    }

    @GetMapping("/tipo/{tipoVehiculo}")
    public ResponseEntity<List<Vehiculo>> obtenerPorTipo(@PathVariable String tipoVehiculo) {
        return ResponseEntity.ok(vehiculoService.obtenerPorTipo(tipoVehiculo));
    }

    @GetMapping("/mensajero/{idMensajero}")
    public ResponseEntity<List<Vehiculo>> obtenerPorMensajero(@PathVariable Integer idMensajero) {
        return ResponseEntity.ok(vehiculoService.obtenerPorMensajero(idMensajero));
    }

    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<VehiculoDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(vehiculoService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<VehiculoDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return vehiculoService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/activos")
    public ResponseEntity<List<VehiculoDTO>> obtenerActivosDTO() {
        return ResponseEntity.ok(vehiculoService.obtenerVehiculosActivosDTO());
    }

    @PostMapping("/dto")
    public ResponseEntity<VehiculoDTO> crearDesdeDTO(@Valid @RequestBody VehiculoRequestDTO vehiculoRequest) {
        try {
            Vehiculo vehiculo = vehiculoService.crearVehiculoDesdeDTO(vehiculoRequest);
            VehiculoDTO vehiculoDTO = new VehiculoDTO(vehiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}