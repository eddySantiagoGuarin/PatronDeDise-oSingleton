package com.ejemplo.academico.controller;

import com.ejemplo.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para manejar las solicitudes relacionadas con instructores.
 * Este controlador utiliza el servicio de estadísticas para mantener un conteo
 * de las consultas realizadas a la lista de instructores.
 */
@RestController
@RequestMapping("/instructores")
public class InstructorController {

    private final EstadisticasService estadisticas;

    public InstructorController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public String listarInstructores() {
        estadisticas.incrementarInstructores();
        return "Listado de instructores";
    }
}
