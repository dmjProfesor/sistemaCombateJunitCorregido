/**
 * 
 */
package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * 
 */
class SistemaCombateTest {
	SistemaCombate sistemaCombate;

	@BeforeEach
	void setUp() {
		sistemaCombate = new SistemaCombate();
	}

	@Test
	void calcularDanioTest() {
		assertEquals(50, sistemaCombate.calcularDanio(100, 50, false));
	}

	@Test
	void calcularDanioDefTest() {
		assertEquals(0, sistemaCombate.calcularDanio(100, 150, false));
	}

	@Test
	void calcularDanioAtkNegTest() {
		assertEquals(-1, sistemaCombate.calcularDanio(-100, 50, false));
	}

	@Test
	void calcularDanioDefNegTest() {
		assertEquals(-1, sistemaCombate.calcularDanio(100, -50, false));
	}

	@Test
	void calcularDanioCritTest() {
		assertEquals(150, sistemaCombate.calcularDanio(100, 50, true));
	}

	@Test
	void calcularDanioAtk0Test() {
		assertEquals(0, sistemaCombate.calcularDanio(0, 50, false));
	}
}
