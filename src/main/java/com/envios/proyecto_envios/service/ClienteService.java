package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.request.ClienteRequestDTO;
import com.envios.proyecto_envios.dto.response.ClienteDTO;
import com.envios.proyecto_envios.model.Cliente;
import com.envios.proyecto_envios.model.Usuario;
import com.envios.proyecto_envios.repository.ClienteRepository;
import com.envios.proyecto_envios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Métodos existentes...
    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> obtenerPorId(Integer id) {
        return clienteRepository.findById(id);
    }

    public Cliente crearClienteCompleto(Cliente cliente, Usuario usuario) {
        if (usuarioRepository.existsByCorreoElectronico(usuario.getCorreoElectronico())) {
            throw new RuntimeException("El correo electrónico ya está registrado");
        }

        if (cliente.getNumeroDocumento() != null &&
                clienteRepository.findByNumeroDocumento(cliente.getNumeroDocumento()).isPresent()) {
            throw new RuntimeException("El número de documento ya está registrado");
        }

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        cliente.setUsuario(usuarioGuardado);

        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Integer id, Cliente clienteActualizado) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    Usuario usuario = cliente.getUsuario();
                    usuario.setNombre(clienteActualizado.getUsuario().getNombre());
                    usuario.setDireccion(clienteActualizado.getUsuario().getDireccion());
                    usuario.setTelefono(clienteActualizado.getUsuario().getTelefono());

                    cliente.setTipoDocumento(clienteActualizado.getTipoDocumento());
                    cliente.setNumeroDocumento(clienteActualizado.getNumeroDocumento());
                    cliente.setFechaNacimiento(clienteActualizado.getFechaNacimiento());
                    cliente.setPreferencias(clienteActualizado.getPreferencias());

                    usuarioRepository.save(usuario);
                    return clienteRepository.save(cliente);
                })
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public void desactivarCliente(Integer id) {
        clienteRepository.findById(id).ifPresent(cliente -> {
            cliente.getUsuario().setActivo(false);
            usuarioRepository.save(cliente.getUsuario());
        });
    }

    public List<Cliente> obtenerClientesActivos() {
        return clienteRepository.findClientesActivos();
    }

    // NUEVOS MÉTODOS DTO
    public List<ClienteDTO> obtenerTodosDTO() {
        return clienteRepository.findAll().stream()
                .map(ClienteDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<ClienteDTO> obtenerPorIdDTO(Integer id) {
        return clienteRepository.findById(id)
                .map(ClienteDTO::new);
    }

    public Cliente crearClienteDesdeDTO(ClienteRequestDTO clienteRequest) {
        // Crear usuario
        Usuario usuario = new Usuario();
        usuario.setNombre(clienteRequest.getNombre());
        usuario.setDireccion(clienteRequest.getDireccion());
        usuario.setCorreoElectronico(clienteRequest.getCorreoElectronico());
        usuario.setTelefono(clienteRequest.getTelefono());

        // Crear cliente
        Cliente cliente = new Cliente();
        cliente.setTipoDocumento(clienteRequest.getTipoDocumento());
        cliente.setNumeroDocumento(clienteRequest.getNumeroDocumento());
        cliente.setFechaNacimiento(clienteRequest.getFechaNacimiento());
        cliente.setPreferencias(clienteRequest.getPreferencias());

        return crearClienteCompleto(cliente, usuario);
    }
}