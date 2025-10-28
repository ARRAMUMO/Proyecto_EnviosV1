package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.response.SeguimientoDTO;
import com.envios.proyecto_envios.model.Seguimiento;
import com.envios.proyecto_envios.service.SeguimientoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seguimientos")
@CrossOrigin(origins = "*")
public class SeguimientoController {

    @Autowired
    private SeguimientoService seguimientoService;

    @GetMapping
    public ResponseEntity<List<Seguimiento>> obtenerTodos() {
        return ResponseEntity.ok(seguimientoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seguimiento> obtenerPorId(@PathVariable Integer id) {
        return seguimientoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/envio/{idEnvio}")
    public ResponseEntity<List<Seguimiento>> obtenerPorEnvio(@PathVariable Integer idEnvio) {
        return ResponseEntity.ok(seguimientoService.obtenerPorEnvio(idEnvio));
    }

    @GetMapping("/envio/{idEnvio}/ultimo")
    public ResponseEntity<Seguimiento> obtenerUltimoPorEnvio(@PathVariable Integer idEnvio) {
        return seguimientoService.obtenerUltimoPorEnvio(idEnvio)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/estado/{idEstado}")
    public ResponseEntity<List<Seguimiento>> obtenerPorEstado(@PathVariable Integer idEstado) {
        return ResponseEntity.ok(seguimientoService.obtenerPorEstado(idEstado));
    }

    @PostMapping
    public ResponseEntity<Seguimiento> crear(@Valid @RequestBody Seguimiento seguimiento) {
        try {
            Seguimiento nuevoSeguimiento = seguimientoService.crear(seguimiento);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoSeguimiento);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<SeguimientoDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(seguimientoService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<SeguimientoDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return seguimientoService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/envio/{idEnvio}")
    public ResponseEntity<List<SeguimientoDTO>> obtenerPorEnvioDTO(@PathVariable Integer idEnvio) {
        return ResponseEntity.ok(seguimientoService.obtenerPorEnvioDTO(idEnvio));
    }


}