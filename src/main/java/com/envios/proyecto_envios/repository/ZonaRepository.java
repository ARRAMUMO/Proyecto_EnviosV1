package com.envios.proyecto_envios.repository;


import com.envios.proyecto_envios.model.Zona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ZonaRepository extends JpaRepository<Zona, Integer> {
    List<Zona> findByActivoTrue();
    Optional<Zona> findByNombre(String nombre);
}