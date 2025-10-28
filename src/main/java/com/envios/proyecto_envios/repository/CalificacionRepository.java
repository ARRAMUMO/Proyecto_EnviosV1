package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CalificacionRepository extends JpaRepository<Calificacion, Integer> {
    Optional<Calificacion> findByEnvioIdEnvio(Integer idEnvio);
    List<Calificacion> findByMensajeroIdMensajero(Integer idMensajero);
    List<Calificacion> findByClienteIdCliente(Integer idCliente);

    @Query("SELECT AVG(c.puntuacion) FROM Calificacion c WHERE c.mensajero.idMensajero = :idMensajero")
    Double findPromedioCalificacionByMensajero(Integer idMensajero);

    @Query("SELECT c FROM Calificacion c WHERE c.puntuacion >= :minPuntuacion")
    List<Calificacion> findByPuntuacionGreaterThanEqual(Integer minPuntuacion);
}