package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.response.EstadoPagoDTO;
import com.envios.proyecto_envios.model.EstadoPago;
import com.envios.proyecto_envios.service.EstadoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados-pago")
@CrossOrigin(origins = "*")
public class EstadoPagoController {

    @Autowired
    private EstadoPagoService estadoPagoService;

    @GetMapping
    public ResponseEntity<List<EstadoPago>> obtenerTodos() {
        return ResponseEntity.ok(estadoPagoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoPago> obtenerPorId(@PathVariable Integer id) {
        return estadoPagoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<EstadoPago> obtenerPorNombre(@PathVariable String nombre) {
        try {
            EstadoPago estadoPago = estadoPagoService.obtenerPorNombre(nombre);
            return ResponseEntity.ok(estadoPago);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/pendiente")
    public ResponseEntity<EstadoPago> obtenerEstadoPendiente() {
        try {
            EstadoPago estadoPago = estadoPagoService.obtenerEstadoPendiente();
            return ResponseEntity.ok(estadoPago);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/completado")
    public ResponseEntity<EstadoPago> obtenerEstadoCompletado() {
        try {
            EstadoPago estadoPago = estadoPagoService.obtenerEstadoCompletado();
            return ResponseEntity.ok(estadoPago);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Agregar estos endpoints:
    @GetMapping("/dto")
    public ResponseEntity<List<EstadoPagoDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(estadoPagoService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<EstadoPagoDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return estadoPagoService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}