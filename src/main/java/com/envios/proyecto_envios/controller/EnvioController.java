package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.request.EnvioRequestDTO;
import com.envios.proyecto_envios.dto.response.EnvioDTO;
import com.envios.proyecto_envios.model.Envio;
import com.envios.proyecto_envios.service.EnvioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/envios")
@CrossOrigin(origins = "*")
public class EnvioController {

    @Autowired
    private EnvioService envioService;

    @GetMapping
    public ResponseEntity<List<Envio>> obtenerTodos() {
        return ResponseEntity.ok(envioService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Envio> obtenerPorId(@PathVariable Integer id) {
        return envioService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Envio>> obtenerPorCliente(@PathVariable Integer idCliente) {
        return ResponseEntity.ok(envioService.obtenerEnviosPorCliente(idCliente));
    }

    @GetMapping("/estado/{idEstado}")
    public ResponseEntity<List<Envio>> obtenerPorEstado(@PathVariable Integer idEstado) {
        return ResponseEntity.ok(envioService.obtenerEnviosPorEstado(idEstado));
    }

    @PostMapping
    public ResponseEntity<Envio> crear(@Valid @RequestBody Envio envio) {
        try {
            Envio nuevoEnvio = envioService.crearEnvio(envio);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEnvio);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> actualizarEstado(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> updates) {

        Integer idNuevoEstado = Integer.valueOf(updates.get("idEstado").toString());
        String observaciones = (String) updates.get("observaciones");

        envioService.actualizarEstadoEnvio(id, idNuevoEstado, observaciones);
        return ResponseEntity.ok().build();
    }

    // Agregar estos endpoints:
    @GetMapping("/dto")
    public ResponseEntity<List<EnvioDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(envioService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<EnvioDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return envioService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/dto/cliente/{idCliente}")
    public ResponseEntity<List<EnvioDTO>> obtenerPorClienteDTO(@PathVariable Integer idCliente) {
        return ResponseEntity.ok(envioService.obtenerEnviosPorClienteDTO(idCliente));
    }

    @PostMapping("/dto")
    public ResponseEntity<EnvioDTO> crearDesdeDTO(@Valid @RequestBody EnvioRequestDTO envioRequest) {
        try {
            Envio envio = envioService.crearEnvioDesdeDTO(envioRequest);
            EnvioDTO envioDTO = new EnvioDTO(envio);
            return ResponseEntity.status(HttpStatus.CREATED).body(envioDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}