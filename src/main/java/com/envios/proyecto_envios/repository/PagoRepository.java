package com.envios.proyecto_envios.repository;


import com.envios.proyecto_envios.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {
    Optional<Pago> findByReferenciaPago(String referenciaPago);
    List<Pago> findByClienteIdCliente(Integer idCliente);

    @Query("SELECT p FROM Pago p WHERE p.estado.nombre = :estado")
    List<Pago> findByEstadoNombre(String estado);

    @Query("SELECT p FROM Pago p WHERE p.fecha BETWEEN :fechaInicio AND :fechaFin")
    List<Pago> findByFechaBetween(java.time.LocalDateTime fechaInicio, java.time.LocalDateTime fechaFin);
}