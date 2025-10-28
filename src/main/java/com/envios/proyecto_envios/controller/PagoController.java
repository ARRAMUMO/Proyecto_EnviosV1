package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.request.PagoRequestDTO;
import com.envios.proyecto_envios.dto.response.PagoDTO;
import com.envios.proyecto_envios.model.Pago;
import com.envios.proyecto_envios.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins = "*")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @GetMapping
    public ResponseEntity<List<Pago>> obtenerTodos() {
        return ResponseEntity.ok(pagoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pago> obtenerPorId(@PathVariable Integer id) {
        return pagoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<Pago>> obtenerPorCliente(@PathVariable Integer idCliente) {
        return ResponseEntity.ok(pagoService.obtenerPagosPorCliente(idCliente));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Pago>> obtenerPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(pagoService.obtenerPagosPorEstado(estado));
    }

    @GetMapping("/envio/{idEnvio}")
    public ResponseEntity<Pago> obtenerPorEnvio(@PathVariable Integer idEnvio) {
        return pagoService.obtenerPagoPorEnvio(idEnvio)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pago> crear(@Valid @RequestBody Pago pago) {
        try {
            Pago nuevoPago = pagoService.crearPago(pago);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPago);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PatchMapping("/{id}/procesar")
    public ResponseEntity<Pago> procesarPago(@PathVariable Integer id) {
        try {
            Pago pagoProcesado = pagoService.procesarPago(id);
            return ResponseEntity.ok(pagoProcesado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/marcar-fallido")
    public ResponseEntity<Pago> marcarPagoFallido(@PathVariable Integer id, @RequestBody Map<String, String> request) {
        try {
            String motivo = request.get("motivo");
            Pago pagoFallido = pagoService.marcarPagoFallido(id, motivo);
            return ResponseEntity.ok(pagoFallido);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<PagoDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(pagoService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<PagoDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return pagoService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/dto")
    public ResponseEntity<PagoDTO> crearDesdeDTO(@Valid @RequestBody PagoRequestDTO pagoRequest) {
        try {
            Pago pago = pagoService.crearPagoDesdeDTO(pagoRequest);
            PagoDTO pagoDTO = new PagoDTO(pago);
            return ResponseEntity.status(HttpStatus.CREATED).body(pagoDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

}