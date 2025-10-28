package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.Administrador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Integer> {

    @Query("SELECT a FROM Administrador a WHERE a.usuario.correoElectronico = :email")
    Optional<Administrador> findByUsuarioEmail(String email);

    @Query("SELECT a FROM Administrador a WHERE a.activo = true")
    List<Administrador> findAdministradoresActivos();

    List<Administrador> findByNivelAcceso(Integer nivelAcceso);

    List<Administrador> findByDepartamento(String departamento);

    @Query("SELECT a FROM Administrador a WHERE a.nivelAcceso >= :nivelMinimo AND a.activo = true")
    List<Administrador> findByNivelAccesoMinimo(Integer nivelMinimo);

    @Query("SELECT a FROM Administrador a ORDER BY a.fechaRegistro DESC")
    List<Administrador> findUltimosAdministradoresRegistrados();

    @Query("SELECT a FROM Administrador a WHERE a.ultimoAcceso IS NOT NULL ORDER BY a.ultimoAcceso DESC")
    List<Administrador> findAdministradoresActivosRecientemente();
}