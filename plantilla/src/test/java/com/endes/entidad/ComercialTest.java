package com.endes.entidad;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ComercialTest {
	
	@Test
	void testgetVentas() {
		Comercial c1 = new Comercial("55375078U", "Samuel", "Domínguez", 200.0, 20.0);
		double resultadoEsperado = 20.0;
		double resultado = c1.getVentas();
		assertEquals(resultadoEsperado, resultado, 0.001);
	}
	
	@Test
	void testsetVentas() {
		Comercial c1 = new Comercial("55375078U", "Samuel", "Domínguez", 200.0, 20.0);
		c1.setVentas(10.0);
		double resultadoEsperado = 10.0;
		double resultado = c1.getVentas();
		assertEquals(resultadoEsperado, resultado, 0.001);
		
		IllegalArgumentException excepcion = assertThrows(IllegalArgumentException.class, 
				() -> {c1.setVentas(-10);});
		
		String resultadoEsperado2 = excepcion.getMessage(); 
		String resultado2 = "Las ventas no pueden ser negativas";
		
		assertEquals(resultadoEsperado2, resultado2);
	}
	
	@Test
	void testcalcularExtra() {
		Comercial c1 = new Comercial("55375078U", "Samuel", "Domínguez", 200.0, 20.0);
		
		Double resultadoEsperado = 2.0;
		Double resultado = c1.calcularExtra();
		
		assertEquals(resultadoEsperado, resultado, 0.001);
	}
	
	@Test
	void testgetSueldo() {
		Comercial c1 = new Comercial("55375078U", "Samuel", "Domínguez", 200.0, 20.0);
		
		double resultadoEsperado = 202.0;
		double resultado = c1.getSueldo();
		
		assertEquals(resultadoEsperado, resultado, 0.001);
		
		c1.setVentas(30.0);
		
		double resultadoEsperado2 = 203.0;
		double resultado2 = c1.getSueldo();
		
		assertEquals(resultadoEsperado2, resultado2, 0.001);
		
	}

}
