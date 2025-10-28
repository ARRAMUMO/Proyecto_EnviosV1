package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.response.MetodoPagoDTO;
import com.envios.proyecto_envios.model.MetodoPago;
import com.envios.proyecto_envios.service.MetodoPagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metodos-pago")
@CrossOrigin(origins = "*")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoService metodoPagoService;

    @GetMapping
    public ResponseEntity<List<MetodoPago>> obtenerTodos() {
        return ResponseEntity.ok(metodoPagoService.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<MetodoPago>> obtenerActivos() {
        return ResponseEntity.ok(metodoPagoService.obtenerActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetodoPago> obtenerPorId(@PathVariable Integer id) {
        return metodoPagoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<MetodoPago> obtenerPorNombre(@PathVariable String nombre) {
        return metodoPagoService.obtenerPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Agregar estos endpoints:
    @GetMapping("/dto")
    public ResponseEntity<List<MetodoPagoDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(metodoPagoService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<MetodoPagoDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return metodoPagoService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/activos")
    public ResponseEntity<List<MetodoPagoDTO>> obtenerActivosDTO() {
        return ResponseEntity.ok(metodoPagoService.obtenerActivosDTO());
    }

}