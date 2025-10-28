package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.Mensajero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MensajeroRepository extends JpaRepository<Mensajero, Integer> {

    @Query("SELECT m FROM Mensajero m WHERE m.usuario.correoElectronico = :email")
    Optional<Mensajero> findByUsuarioEmail(String email);

    Optional<Mensajero> findByLicencia(String licencia);

    @Query("SELECT m FROM Mensajero m WHERE m.activo = true")
    List<Mensajero> findMensajerosActivos();

    @Query("SELECT m FROM Mensajero m WHERE m.fechaVencimientoLicencia >= CURRENT_DATE AND m.activo = true")
    List<Mensajero> findMensajerosConLicenciaVigente();

    List<Mensajero> findByTipoLicencia(String tipoLicencia);

    @Query("SELECT m FROM Mensajero m WHERE m.activo = true ORDER BY m.calificacionPromedio DESC")
    List<Mensajero> findTopMensajerosByCalificacion();

    @Query("SELECT m FROM Mensajero m WHERE m.activo = true AND " +
            "(SELECT COUNT(e) FROM Envio e WHERE e.mensajero = m AND e.estado.nombre NOT IN ('Entregado', 'Cancelado')) < 5")
    List<Mensajero> findMensajerosDisponibles();

    @Query("SELECT m FROM Mensajero m WHERE m.activo = true ORDER BY m.totalEntregas DESC")
    List<Mensajero> findMensajerosPorTotalEntregas();
}