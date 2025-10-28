package com.envios.proyecto_envios.service;

import com.envios.proyecto_envios.dto.request.MensajeroRequestDTO;
import com.envios.proyecto_envios.dto.response.MensajeroDTO;
import com.envios.proyecto_envios.model.Mensajero;
import com.envios.proyecto_envios.model.Usuario;
import com.envios.proyecto_envios.repository.MensajeroRepository;
import com.envios.proyecto_envios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class MensajeroService {

    @Autowired
    private MensajeroRepository mensajeroRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Métodos existentes...
    public List<Mensajero> obtenerTodos() {
        return mensajeroRepository.findAll();
    }

    public List<Mensajero> obtenerMensajerosActivos() {
        return mensajeroRepository.findMensajerosActivos();
    }

    public List<Mensajero> obtenerMensajerosDisponibles() {
        return mensajeroRepository.findMensajerosDisponibles();
    }

    public List<Mensajero> obtenerMensajerosConLicenciaVigente() {
        return mensajeroRepository.findMensajerosConLicenciaVigente();
    }

    public Optional<Mensajero> obtenerPorId(Integer id) {
        return mensajeroRepository.findById(id);
    }

    public Mensajero crearMensajeroCompleto(Mensajero mensajero, Usuario usuario) {
        if (usuarioRepository.existsByCorreoElectronico(usuario.getCorreoElectronico())) {
            throw new RuntimeException("El correo electrónico ya está registrado");
        }

        if (mensajero.getLicencia() != null &&
                mensajeroRepository.findByLicencia(mensajero.getLicencia()).isPresent()) {
            throw new RuntimeException("La licencia ya está registrada");
        }

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        mensajero.setUsuario(usuarioGuardado);

        if (mensajero.getFechaContratacion() == null) {
            mensajero.setFechaContratacion(LocalDate.now());
        }

        return mensajeroRepository.save(mensajero);
    }

    public Mensajero actualizar(Integer id, Mensajero mensajeroActualizado) {
        return mensajeroRepository.findById(id)
                .map(mensajero -> {
                    Usuario usuario = mensajero.getUsuario();
                    usuario.setNombre(mensajeroActualizado.getUsuario().getNombre());
                    usuario.setDireccion(mensajeroActualizado.getUsuario().getDireccion());
                    usuario.setTelefono(mensajeroActualizado.getUsuario().getTelefono());

                    mensajero.setLicencia(mensajeroActualizado.getLicencia());
                    mensajero.setTipoLicencia(mensajeroActualizado.getTipoLicencia());
                    mensajero.setFechaVencimientoLicencia(mensajeroActualizado.getFechaVencimientoLicencia());
                    mensajero.setSalarioBase(mensajeroActualizado.getSalarioBase());

                    usuarioRepository.save(usuario);
                    return mensajeroRepository.save(mensajero);
                })
                .orElseThrow(() -> new RuntimeException("Mensajero no encontrado"));
    }

    public void desactivarMensajero(Integer id) {
        mensajeroRepository.findById(id).ifPresent(mensajero -> {
            mensajero.setActivo(false);
            mensajeroRepository.save(mensajero);
        });
    }

    public void activarMensajero(Integer id) {
        mensajeroRepository.findById(id).ifPresent(mensajero -> {
            mensajero.setActivo(true);
            mensajeroRepository.save(mensajero);
        });
    }

    public Mensajero actualizarCalificacion(Integer idMensajero, Integer nuevaCalificacion) {
        return mensajeroRepository.findById(idMensajero)
                .map(mensajero -> {
                    mensajero.actualizarCalificacion();
                    mensajero.setTotalEntregas(mensajero.getTotalEntregas() + 1);
                    return mensajeroRepository.save(mensajero);
                })
                .orElseThrow(() -> new RuntimeException("Mensajero no encontrado"));
    }

    public List<Mensajero> obtenerTopMensajeros() {
        return mensajeroRepository.findTopMensajerosByCalificacion();
    }

    // NUEVOS MÉTODOS DTO
    public List<MensajeroDTO> obtenerTodosDTO() {
        return mensajeroRepository.findAll().stream()
                .map(MensajeroDTO::new)
                .collect(Collectors.toList());
    }

    public Optional<MensajeroDTO> obtenerPorIdDTO(Integer id) {
        return mensajeroRepository.findById(id)
                .map(MensajeroDTO::new);
    }

    public List<MensajeroDTO> obtenerMensajerosActivosDTO() {
        return mensajeroRepository.findMensajerosActivos().stream()
                .map(MensajeroDTO::new)
                .collect(Collectors.toList());
    }

    public Mensajero crearMensajeroDesdeDTO(MensajeroRequestDTO mensajeroRequest) {
        Usuario usuario = new Usuario();
        usuario.setNombre(mensajeroRequest.getNombre());
        usuario.setDireccion(mensajeroRequest.getDireccion());
        usuario.setCorreoElectronico(mensajeroRequest.getCorreoElectronico());
        usuario.setTelefono(mensajeroRequest.getTelefono());

        Mensajero mensajero = new Mensajero();
        mensajero.setLicencia(mensajeroRequest.getLicencia());
        mensajero.setTipoLicencia(mensajeroRequest.getTipoLicencia());
        mensajero.setFechaContratacion(mensajeroRequest.getFechaContratacion());
        mensajero.setFechaVencimientoLicencia(mensajeroRequest.getFechaVencimientoLicencia());
        mensajero.setSalarioBase(mensajeroRequest.getSalarioBase());

        return crearMensajeroCompleto(mensajero, usuario);
    }
}