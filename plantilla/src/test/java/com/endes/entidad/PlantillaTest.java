package com.endes.entidad;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
/**
 * Pruebas unitarias para la clase Plantilla.
 */
class PlantillaTest {
    private Plantilla plantilla;

    @BeforeEach
    @DisplayName("Inicialización de la plantilla de empleados")
    void setUp() {
        plantilla = new Plantilla();
    }

    /**
     * Prueba que verifica que no se puedan contratar empleados con el mismo DNI.
     */

    @Test
    @DisplayName("No permite contratar empleados con el mismo DNI")
    void testContratarEmpleado_Duplicado() {
        Empleado tecnico1 = new Tecnico("11111111H", "Alejandro", "Fernández", 1000.0, 1);
        Empleado tecnico2 = new Tecnico("11111111H", "Carlos", "Pérez", 1200.0, 2); // Mismo DNI que el primero

        // Se permite el primer contrato
        assertDoesNotThrow(() -> plantilla.contratarEmpleado(tecnico1));

        // Intentar contratar otro empleado con el mismo DNI debería lanzar una excepción
        Exception ex = assertThrows(IllegalArgumentException.class, () -> plantilla.contratarEmpleado(tecnico2));

        // Verificar el mensaje de la excepción
        assertEquals("El empleado con DNI 11111111H ya está contratado", ex.getMessage());
    }
    
    
    @Test
    void testContratarEmpleado() {
    	Empleado tecnico1 = new Tecnico("11111111H", "Alejandro", "Fernández", 1000.0, 1);
    	Plantilla plantilla1 = new Plantilla();
    	
    	plantilla1.contratarEmpleado(tecnico1);
   
    	String resultadoEsperado = "Alejandro";
    	String resultado = plantilla1.getEmpleadosPorNombre("Alejandro").get(0).getNombre();
    	
    	
    	assertEquals(resultadoEsperado, resultado);
    }
 
    @Test
    void testgetEmpleadosPorNombre() {
    	Empleado tecnico1 = new Tecnico("11111111T", "Pepe", "Hernández", 2000.0, 2);
    	Plantilla plantilla1 = new Plantilla();
    	
    	plantilla1.contratarEmpleado(tecnico1);
    	
    	String resultadoEsperado = "11111111T";
    	String resultado = plantilla1.getEmpleadosPorNombre("Pepe").get(0).getDni();
    	
    	assertEquals(resultadoEsperado, resultado);
    }
}