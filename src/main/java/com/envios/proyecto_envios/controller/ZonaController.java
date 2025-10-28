package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.response.ZonaDTO;
import com.envios.proyecto_envios.model.Zona;
import com.envios.proyecto_envios.service.ZonaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zonas")
@CrossOrigin(origins = "*")
public class ZonaController {

    @Autowired
    private ZonaService zonaService;

    @GetMapping
    public ResponseEntity<List<Zona>> obtenerTodas() {
        return ResponseEntity.ok(zonaService.obtenerTodas());
    }

    @GetMapping("/activas")
    public ResponseEntity<List<Zona>> obtenerActivas() {
        return ResponseEntity.ok(zonaService.obtenerZonasActivas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Zona> obtenerPorId(@PathVariable Integer id) {
        return zonaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Zona> obtenerPorNombre(@PathVariable String nombre) {
        return zonaService.obtenerPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Zona> crear(@Valid @RequestBody Zona zona) {
        try {
            Zona nuevaZona = zonaService.crear(zona);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaZona);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Zona> actualizar(@PathVariable Integer id, @Valid @RequestBody Zona zona) {
        try {
            Zona zonaActualizada = zonaService.actualizar(id, zona);
            return ResponseEntity.ok(zonaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        zonaService.desactivarZona(id);
        return ResponseEntity.noContent().build();
    }

    // Agregar estos endpoints:
    @GetMapping("/dto")
    public ResponseEntity<List<ZonaDTO>> obtenerTodasDTO() {
        return ResponseEntity.ok(zonaService.obtenerTodasDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<ZonaDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return zonaService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/activas")
    public ResponseEntity<List<ZonaDTO>> obtenerActivasDTO() {
        return ResponseEntity.ok(zonaService.obtenerZonasActivasDTO());
    }
}