package com.example;

import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Tarea> tareas;

    public Agenda() {
        this.tareas = new ArrayList<>();
    }

    public void agregarTarea(String descripcion) {
        if (descripcion != null && !descripcion.trim().isEmpty()) {
            tareas.add(new Tarea(descripcion));
        }
    }

    public void marcarComoCompletada(int index) {
        if (index >= 0 && index < tareas.size()) {
            tareas.get(index).marcarComoCompletada();
        }
    }

    public List<Tarea> listarTareas() {
        return new ArrayList<>(tareas);
    }
}
