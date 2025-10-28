package com.envios.proyecto_envios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class ProyectoEnviosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProyectoEnviosApplication.class, args);
        System.out.println("========================================");
        System.out.println("✅ Sistema de Envíos iniciado correctamente");
        System.out.println("🌐 Accede a: http://localhost:8080");
        System.out.println("📊 API REST: http://localhost:8080/api/");
        System.out.println("========================================");
    }
}
