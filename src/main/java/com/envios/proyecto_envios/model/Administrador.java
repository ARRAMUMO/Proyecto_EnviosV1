package com.envios.proyecto_envios.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Administrador")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Administrador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAdministrador")
    private Integer idAdministrador;

    @OneToOne
    @JoinColumn(name = "idUsuario", nullable = false)
    private Usuario usuario;

    @Column(name = "nivelAcceso")
    private Integer nivelAcceso = 1;

    @Column(name = "departamento", length = 50)
    private String departamento;

    @Column(name = "fechaRegistro", updatable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "ultimoAcceso")
    private LocalDateTime ultimoAcceso;

    @Column(name = "activo")
    private Boolean activo = true;

    @PrePersist
    protected void onCreate() {
        fechaRegistro = LocalDateTime.now();
    }
}