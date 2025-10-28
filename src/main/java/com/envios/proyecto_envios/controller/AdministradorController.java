package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.request.AdministradorRequestDTO;
import com.envios.proyecto_envios.dto.response.AdministradorDTO;
import com.envios.proyecto_envios.model.Administrador;
import com.envios.proyecto_envios.service.AdministradorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/administradores")
@CrossOrigin(origins = "*")
public class AdministradorController {

    @Autowired
    private AdministradorService administradorService;

    @GetMapping
    public ResponseEntity<List<Administrador>> obtenerTodos() {
        return ResponseEntity.ok(administradorService.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Administrador>> obtenerActivos() {
        return ResponseEntity.ok(administradorService.obtenerAdministradoresActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administrador> obtenerPorId(@PathVariable Integer id) {
        return administradorService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Administrador> crear(@Valid @RequestBody Administrador administrador) {
        try {
            Administrador nuevoAdministrador = administradorService.crearAdministradorCompleto(administrador, administrador.getUsuario());
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoAdministrador);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Administrador> actualizar(@PathVariable Integer id, @Valid @RequestBody Administrador administrador) {
        try {
            Administrador administradorActualizado = administradorService.actualizar(id, administrador);
            return ResponseEntity.ok(administradorActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        administradorService.desactivarAdministrador(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable Integer id) {
        administradorService.activarAdministrador(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/registrar-acceso")
    public ResponseEntity<Void> registrarUltimoAcceso(@PathVariable Integer id) {
        administradorService.registrarUltimoAcceso(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/nivel-acceso/{nivelAcceso}")
    public ResponseEntity<List<Administrador>> obtenerPorNivelAcceso(@PathVariable Integer nivelAcceso) {
        return ResponseEntity.ok(administradorService.obtenerPorNivelAcceso(nivelAcceso));
    }

    @GetMapping("/departamento/{departamento}")
    public ResponseEntity<List<Administrador>> obtenerPorDepartamento(@PathVariable String departamento) {
        return ResponseEntity.ok(administradorService.obtenerPorDepartamento(departamento));
    }
    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<AdministradorDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(administradorService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<AdministradorDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return administradorService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/dto")
    public ResponseEntity<AdministradorDTO> crearDesdeDTO(@Valid @RequestBody AdministradorRequestDTO administradorRequest) {
        try {
            Administrador administrador = administradorService.crearAdministradorDesdeDTO(administradorRequest);
            AdministradorDTO administradorDTO = new AdministradorDTO(administrador);
            return ResponseEntity.status(HttpStatus.CREATED).body(administradorDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}