package com.ejemplo.academico;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la API REST del sistema academico.
 *
 * Este proyecto demuestra el comportamiento del patron Singleton
 * aplicado de forma automatica por el contenedor IoC de Spring Boot:
 * todos los controladores comparten una unica instancia de
 * EstadisticasService, sin necesidad de implementar el patron
 * manualmente (sin constructor privado, sin variable estatica,
 * sin metodo obtenerInstancia()).
 */
@SpringBootApplication
public class SistemaAcademicoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SistemaAcademicoApplication.class, args);
    }

}
