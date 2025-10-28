package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findByNumeroDocumento(String numeroDocumento);

    @Query("SELECT c FROM Cliente c WHERE c.usuario.activo = true")
    List<Cliente> findClientesActivos();

    @Query("SELECT c FROM Cliente c WHERE c.usuario.correoElectronico = :email")
    Optional<Cliente> findByUsuarioEmail(String email);
}