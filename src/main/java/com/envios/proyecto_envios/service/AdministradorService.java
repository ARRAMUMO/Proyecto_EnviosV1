package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.request.AdministradorRequestDTO;
import com.envios.proyecto_envios.dto.response.AdministradorDTO;
import com.envios.proyecto_envios.model.Administrador;
import com.envios.proyecto_envios.model.Usuario;
import com.envios.proyecto_envios.repository.AdministradorRepository;
import com.envios.proyecto_envios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class AdministradorService {

    @Autowired
    private AdministradorRepository administradorRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Métodos existentes...
    public List<Administrador> obtenerTodos() {
        return administradorRepository.findAll();
    }

    public List<Administrador> obtenerAdministradoresActivos() {
        return administradorRepository.findAdministradoresActivos();
    }

    public Optional<Administrador> obtenerPorId(Integer id) {
        return administradorRepository.findById(id);
    }

    public Administrador crearAdministradorCompleto(Administrador administrador, Usuario usuario) {
        if (usuarioRepository.existsByCorreoElectronico(usuario.getCorreoElectronico())) {
            throw new RuntimeException("El correo electrónico ya está registrado");
        }

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        administrador.setUsuario(usuarioGuardado);

        return administradorRepository.save(administrador);
    }

    public Administrador actualizar(Integer id, Administrador administradorActualizado) {
        return administradorRepository.findById(id)
                .map(administrador -> {
                    Usuario usuario = administrador.getUsuario();
                    usuario.setNombre(administradorActualizado.getUsuario().getNombre());
                    usuario.setDireccion(administradorActualizado.getUsuario().getDireccion());
                    usuario.setTelefono(administradorActualizado.getUsuario().getTelefono());

                    administrador.setNivelAcceso(administradorActualizado.getNivelAcceso());
                    administrador.setDepartamento(administradorActualizado.getDepartamento());

                    usuarioRepository.save(usuario);
                    return administradorRepository.save(administrador);
                })
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado"));
    }

    public void desactivarAdministrador(Integer id) {
        administradorRepository.findById(id).ifPresent(administrador -> {
            administrador.setActivo(false);
            administradorRepository.save(administrador);
        });
    }

    public void activarAdministrador(Integer id) {
        administradorRepository.findById(id).ifPresent(administrador -> {
            administrador.setActivo(true);
            administradorRepository.save(administrador);
        });
    }

    public void registrarUltimoAcceso(Integer id) {
        administradorRepository.findById(id).ifPresent(administrador -> {
            administrador.setUltimoAcceso(LocalDateTime.now());
            administradorRepository.save(administrador);
        });
    }

    public List<Administrador> obtenerPorNivelAcceso(Integer nivelAcceso) {
        return administradorRepository.findByNivelAcceso(nivelAcceso);
    }

    public List<Administrador> obtenerPorDepartamento(String departamento) {
        return administradorRepository.findByDepartamento(departamento);
    }

    // NUEVOS MÉTODOS DTO
    public List<AdministradorDTO> obtenerTodosDTO() {
        return administradorRepository.findAll().stream()
                .map(AdministradorDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<AdministradorDTO> obtenerPorIdDTO(Integer id) {
        return administradorRepository.findById(id)
                .map(AdministradorDTO::new);
    }

    public Administrador crearAdministradorDesdeDTO(AdministradorRequestDTO administradorRequest) {
        Usuario usuario = new Usuario();
        usuario.setNombre(administradorRequest.getNombre());
        usuario.setDireccion(administradorRequest.getDireccion());
        usuario.setCorreoElectronico(administradorRequest.getCorreoElectronico());
        usuario.setTelefono(administradorRequest.getTelefono());

        Administrador administrador = new Administrador();
        administrador.setNivelAcceso(administradorRequest.getNivelAcceso());
        administrador.setDepartamento(administradorRequest.getDepartamento());

        return crearAdministradorCompleto(administrador, usuario);
    }
}