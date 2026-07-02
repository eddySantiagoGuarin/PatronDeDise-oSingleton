package com.ejemplo.academico.service;

import org.springframework.stereotype.Service;

/**
 * Servicio para el manejo de estadísticas del sistema académico.
 * Este servicio mantiene contadores de aprendices, instructores y programas.
 */
@Service
public class EstadisticasService {

    private int totalAprendices;
    private int totalInstructores;
    private int totalProgramas;

    public EstadisticasService() {
        System.out.println("EstadisticasService -> Instancia creada: " + this.hashCode());
    }

    public void incrementarAprendices() {
        totalAprendices++;
    }

    public void incrementarInstructores() {
        totalInstructores++;
    }

    public void incrementarProgramas() {
        totalProgramas++;
    }

    public int obtenerTotalAprendices() {
        return totalAprendices;
    }

    public int obtenerTotalInstructores() {
        return totalInstructores;
    }

    public int obtenerTotalProgramas() {
        return totalProgramas;
    }

    /**
     * Total acumulado de consultas realizadas en el sistema,
     * independientemente del modulo que las genere.
     */
    public int obtenerTotalConsultas() {
        return totalAprendices + totalInstructores + totalProgramas;
    }
}
