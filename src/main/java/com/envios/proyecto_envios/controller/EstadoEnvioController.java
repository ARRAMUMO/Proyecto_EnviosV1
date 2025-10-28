package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.response.EstadoEnvioDTO;
import com.envios.proyecto_envios.model.EstadoEnvio;
import com.envios.proyecto_envios.service.EstadoEnvioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados-envio")
@CrossOrigin(origins = "*")
public class EstadoEnvioController {

    @Autowired
    private EstadoEnvioService estadoEnvioService;

    @GetMapping
    public ResponseEntity<List<EstadoEnvio>> obtenerTodos() {
        return ResponseEntity.ok(estadoEnvioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoEnvio> obtenerPorId(@PathVariable Integer id) {
        return estadoEnvioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<EstadoEnvio> obtenerPorNombre(@PathVariable String nombre) {
        return estadoEnvioService.obtenerPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/orden/{orden}")
    public ResponseEntity<EstadoEnvio> obtenerPorOrden(@PathVariable Integer orden) {
        return estadoEnvioService.obtenerPorOrden(orden)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/pendiente")
    public ResponseEntity<EstadoEnvio> obtenerEstadoPendiente() {
        try {
            EstadoEnvio estadoEnvio = estadoEnvioService.obtenerEstadoPendiente();
            return ResponseEntity.ok(estadoEnvio);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/entregado")
    public ResponseEntity<EstadoEnvio> obtenerEstadoEntregado() {
        try {
            EstadoEnvio estadoEnvio = estadoEnvioService.obtenerEstadoEntregado();
            return ResponseEntity.ok(estadoEnvio);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<EstadoEnvioDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(estadoEnvioService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<EstadoEnvioDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return estadoEnvioService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}