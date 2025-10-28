package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.response.CalificacionDTO;
import com.envios.proyecto_envios.model.Calificacion;
import com.envios.proyecto_envios.service.CalificacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/calificaciones")
@CrossOrigin(origins = "*")
public class CalificacionController {

    @Autowired
    private CalificacionService calificacionService;

    @GetMapping
    public ResponseEntity<List<Calificacion>> obtenerTodas() {
        return ResponseEntity.ok(calificacionService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Calificacion> obtenerPorId(@PathVariable Integer id) {
        return calificacionService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/envio/{idEnvio}")
    public ResponseEntity<Calificacion> obtenerPorEnvio(@PathVariable Integer idEnvio) {
        return calificacionService.obtenerPorEnvio(idEnvio)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/mensajero/{idMensajero}")
    public ResponseEntity<List<Calificacion>> obtenerPorMensajero(@PathVariable Integer idMensajero) {
        return ResponseEntity.ok(calificacionService.obtenerPorMensajero(idMensajero));
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Calificacion>> obtenerPorCliente(@PathVariable Integer idCliente) {
        return ResponseEntity.ok(calificacionService.obtenerPorCliente(idCliente));
    }

    @PostMapping
    public ResponseEntity<Calificacion> crear(@Valid @RequestBody Calificacion calificacion) {
        try {
            Calificacion nuevaCalificacion = calificacionService.crear(calificacion);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaCalificacion);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/altas/{minPuntuacion}")
    public ResponseEntity<List<Calificacion>> obtenerCalificacionesAltas(@PathVariable Integer minPuntuacion) {
        return ResponseEntity.ok(calificacionService.obtenerCalificacionesAltas(minPuntuacion));
    }

    @GetMapping("/mensajero/{idMensajero}/promedio")
    public ResponseEntity<Double> obtenerPromedioMensajero(@PathVariable Integer idMensajero) {
        return ResponseEntity.ok(calificacionService.obtenerPromedioCalificacionMensajero(idMensajero));
    }

    // Agregar estos endpoints:
    @GetMapping("/dto")
    public ResponseEntity<List<CalificacionDTO>> obtenerTodasDTO() {
        return ResponseEntity.ok(calificacionService.obtenerTodasDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<CalificacionDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return calificacionService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/mensajero/{idMensajero}")
    public ResponseEntity<List<CalificacionDTO>> obtenerPorMensajeroDTO(@PathVariable Integer idMensajero) {
        return ResponseEntity.ok(calificacionService.obtenerPorMensajeroDTO(idMensajero));
    }
}