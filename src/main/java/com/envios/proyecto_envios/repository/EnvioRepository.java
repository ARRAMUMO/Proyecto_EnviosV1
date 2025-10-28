package com.envios.proyecto_envios.repository;


import com.envios.proyecto_envios.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnvioRepository extends JpaRepository<Envio, Integer> {
    Optional<Envio> findByCodigoEnvio(String codigoEnvio);

    List<Envio> findByClienteIdCliente(Integer idCliente);

    List<Envio> findByMensajeroIdMensajero(Integer idMensajero);

    @Query("SELECT e FROM Envio e WHERE e.estado.idEstado = :idEstado")
    List<Envio> findByEstado(Integer idEstado);

    @Query("SELECT e FROM Envio e WHERE e.fechaCreacion BETWEEN :fechaInicio AND :fechaFin")
    List<Envio> findByFechaCreacionBetween(java.time.LocalDateTime fechaInicio, java.time.LocalDateTime fechaFin);
}