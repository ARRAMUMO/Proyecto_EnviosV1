package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.Seguimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SeguimientoRepository extends JpaRepository<Seguimiento, Integer> {
    List<Seguimiento> findByEnvioIdEnvio(Integer idEnvio);

    @Query("SELECT s FROM Seguimiento s WHERE s.envio.idEnvio = :idEnvio ORDER BY s.fechaEvento DESC")
    List<Seguimiento> findUltimoSeguimientoByEnvio(Integer idEnvio);

    List<Seguimiento> findByEstadoIdEstado(Integer idEstado);
}