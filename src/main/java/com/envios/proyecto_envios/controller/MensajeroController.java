package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.request.MensajeroRequestDTO;
import com.envios.proyecto_envios.dto.response.MensajeroDTO;
import com.envios.proyecto_envios.model.Mensajero;
import com.envios.proyecto_envios.service.MensajeroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mensajeros")
@CrossOrigin(origins = "*")
public class MensajeroController {

    @Autowired
    private MensajeroService mensajeroService;

    @GetMapping
    public ResponseEntity<List<Mensajero>> obtenerTodos() {
        return ResponseEntity.ok(mensajeroService.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Mensajero>> obtenerActivos() {
        return ResponseEntity.ok(mensajeroService.obtenerMensajerosActivos());
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<Mensajero>> obtenerDisponibles() {
        return ResponseEntity.ok(mensajeroService.obtenerMensajerosDisponibles());
    }

    @GetMapping("/licencia-vigente")
    public ResponseEntity<List<Mensajero>> obtenerConLicenciaVigente() {
        return ResponseEntity.ok(mensajeroService.obtenerMensajerosConLicenciaVigente());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mensajero> obtenerPorId(@PathVariable Integer id) {
        return mensajeroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Mensajero> crear(@Valid @RequestBody Mensajero mensajero) {
        try {
            Mensajero nuevoMensajero = mensajeroService.crearMensajeroCompleto(mensajero, mensajero.getUsuario());
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoMensajero);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mensajero> actualizar(@PathVariable Integer id, @Valid @RequestBody Mensajero mensajero) {
        try {
            Mensajero mensajeroActualizado = mensajeroService.actualizar(id, mensajero);
            return ResponseEntity.ok(mensajeroActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        mensajeroService.desactivarMensajero(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable Integer id) {
        mensajeroService.activarMensajero(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/top")
    public ResponseEntity<List<Mensajero>> obtenerTopMensajeros() {
        return ResponseEntity.ok(mensajeroService.obtenerTopMensajeros());
    }

    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<MensajeroDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(mensajeroService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<MensajeroDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return mensajeroService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/activos")
    public ResponseEntity<List<MensajeroDTO>> obtenerActivosDTO() {
        return ResponseEntity.ok(mensajeroService.obtenerMensajerosActivosDTO());
    }

    @PostMapping("/dto")
    public ResponseEntity<MensajeroDTO> crearDesdeDTO(@Valid @RequestBody MensajeroRequestDTO mensajeroRequest) {
        try {
            Mensajero mensajero = mensajeroService.crearMensajeroDesdeDTO(mensajeroRequest);
            MensajeroDTO mensajeroDTO = new MensajeroDTO(mensajero);
            return ResponseEntity.status(HttpStatus.CREATED).body(mensajeroDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}