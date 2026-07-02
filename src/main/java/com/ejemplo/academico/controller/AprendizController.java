package com.ejemplo.academico.controller;

import com.ejemplo.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para manejar las solicitudes relacionadas con aprendices.
 * Este controlador utiliza el servicio de estadísticas para mantener un conteo
 * de las consultas realizadas a la lista de aprendices.
 * AprendizController
 */
@RestController
@RequestMapping("/aprendices")
public class AprendizController {

    private final EstadisticasService estadisticas;

    public AprendizController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarAprendices() {
        estadisticas.incrementarAprendices();
        return "Listado de aprendices";
    }
}
