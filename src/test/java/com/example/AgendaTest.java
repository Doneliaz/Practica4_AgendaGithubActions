package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class AgendaTest {

    private Agenda agenda;

    @BeforeEach
    public void setUp() {
        agenda = new Agenda();
    }

    @Test
    public void testAgregarTareaSeGuardaCorrectamente() {
        // Arrange
        String descripcionTarea = "Comprar leche";

        // Act
        agenda.agregarTarea(descripcionTarea);
        List<Tarea> tareas = agenda.listarTareas();

        // Assert
        assertEquals(1, tareas.size(), "La lista debería contener exactamente 1 tarea");
        assertEquals(descripcionTarea, tareas.get(0).getDescripcion(), "La descripción de la tarea debe coincidir");
        assertFalse(tareas.get(0).isCompletada(), "La tarea nueva no debería estar completada");
    }

    @Test
    public void testMarcarComoCompletada() {
        agenda.agregarTarea("Aprender Java");
        agenda.marcarComoCompletada(0);

        List<Tarea> tareas = agenda.listarTareas();
        assertTrue(tareas.get(0).isCompletada(), "La tarea debería estar marcada como completada");
    }

    @Test
    public void testListarTareas() {
        agenda.agregarTarea("Tarea 1");
        agenda.agregarTarea("Tarea 2");

        List<Tarea> tareas = agenda.listarTareas();
        assertEquals(2, tareas.size(), "Debería haber 2 tareas en la lista");
    }
}
