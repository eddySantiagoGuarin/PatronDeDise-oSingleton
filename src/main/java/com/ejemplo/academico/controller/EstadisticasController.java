package com.ejemplo.academico.controller;

import com.ejemplo.academico.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Controlador para manejar las solicitudes relacionadas con estadísticas del sistema académico.
 * Este controlador utiliza el servicio de estadísticas para proporcionar un resumen
 * de los contadores de aprendices, instructores y programas, así como el total acumulado de consultas realizadas en el sistema.
 * EstadisticasController
 */
@RestController
@RequestMapping("/estadisticas")
public class EstadisticasController {

    private final EstadisticasService estadisticas;

    public EstadisticasController(EstadisticasService estadisticas) {
        this.estadisticas = estadisticas;
    }

    @GetMapping
    public Map<String, Integer> total() {
        Map<String, Integer> resumen = new LinkedHashMap<>();
        resumen.put("totalAprendices", estadisticas.obtenerTotalAprendices());
        resumen.put("totalInstructores", estadisticas.obtenerTotalInstructores());
        resumen.put("totalProgramas", estadisticas.obtenerTotalProgramas());
        resumen.put("totalConsultas", estadisticas.obtenerTotalConsultas());
        return resumen;
    }
}
