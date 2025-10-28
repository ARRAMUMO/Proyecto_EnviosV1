package com.envios.proyecto_envios.repository;



import com.envios.proyecto_envios.model.EstadoEnvio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstadoEnvioRepository extends JpaRepository<EstadoEnvio, Integer> {
    Optional<EstadoEnvio> findByNombre(String nombre);
    Optional<EstadoEnvio> findByOrden(Integer orden);
}