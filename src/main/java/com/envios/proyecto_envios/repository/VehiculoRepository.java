package com.envios.proyecto_envios.repository;

import com.envios.proyecto_envios.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Integer> {

    Optional<Vehiculo> findByPlaca(String placa);

    @Query("SELECT v FROM Vehiculo v WHERE v.activo = true")
    List<Vehiculo> findVehiculosActivos();

    List<Vehiculo> findByTipoVehiculo(String tipoVehiculo);

    List<Vehiculo> findByEstado(String estado);

    @Query("SELECT v FROM Vehiculo v WHERE v.activo = true AND v.estado = 'Disponible'")
    List<Vehiculo> findVehiculosDisponibles();

    @Query("SELECT v FROM Vehiculo v WHERE v.fechaMantenimiento < CURRENT_DATE OR v.estado = 'En Mantenimiento'")
    List<Vehiculo> findVehiculosConMantenimientoPendiente();

    List<Vehiculo> findByMensajeroIdMensajero(Integer idMensajero);

    @Query("SELECT v FROM Vehiculo v WHERE v.capacidadCarga >= :capacidadMinima AND v.activo = true")
    List<Vehiculo> findByCapacidadCargaMinima(Float capacidadMinima);

    List<Vehiculo> findByMarcaAndModelo(String marca, String modelo);

    @Query("SELECT v FROM Vehiculo v ORDER BY v.kilometraje DESC")
    List<Vehiculo> findVehiculosPorKilometraje();
}