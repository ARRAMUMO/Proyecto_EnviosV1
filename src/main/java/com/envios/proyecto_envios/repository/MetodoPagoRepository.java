package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.MetodoPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MetodoPagoRepository extends JpaRepository<MetodoPago, Integer> {
    List<MetodoPago> findByActivoTrue();
    Optional<MetodoPago> findByNombre(String nombre);
}