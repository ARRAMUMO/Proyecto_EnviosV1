package com.envios.proyecto_envios.controller;

import com.envios.proyecto_envios.dto.request.ClienteRequestDTO;
import com.envios.proyecto_envios.dto.response.ClienteDTO;
import com.envios.proyecto_envios.model.Cliente;
import com.envios.proyecto_envios.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // Endpoints existentes...
    @GetMapping
    public ResponseEntity<List<Cliente>> obtenerTodos() {
        return ResponseEntity.ok(clienteService.obtenerTodos());
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Cliente>> obtenerActivos() {
        return ResponseEntity.ok(clienteService.obtenerClientesActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerPorId(@PathVariable Integer id) {
        return clienteService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente cliente) {
        try {
            Cliente nuevoCliente = clienteService.crearClienteCompleto(cliente, cliente.getUsuario());
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Integer id, @Valid @RequestBody Cliente cliente) {
        try {
            Cliente clienteActualizado = clienteService.actualizar(id, cliente);
            return ResponseEntity.ok(clienteActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        clienteService.desactivarCliente(id);
        return ResponseEntity.noContent().build();
    }

    // NUEVOS ENDPOINTS DTO
    @GetMapping("/dto")
    public ResponseEntity<List<ClienteDTO>> obtenerTodosDTO() {
        return ResponseEntity.ok(clienteService.obtenerTodosDTO());
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<ClienteDTO> obtenerPorIdDTO(@PathVariable Integer id) {
        return clienteService.obtenerPorIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/dto")
    public ResponseEntity<ClienteDTO> crearDesdeDTO(@Valid @RequestBody ClienteRequestDTO clienteRequest) {
        try {
            Cliente cliente = clienteService.crearClienteDesdeDTO(clienteRequest);
            ClienteDTO clienteDTO = new ClienteDTO(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(clienteDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}