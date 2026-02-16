package ejemplocn_2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ValidarDatosTest {
	@Test
	void CP1() {
		assertTrue(ValidarRegistro.ValidarDatos("18", "16589741B", "Española"));
	}

	@Test
	void CP2() {
		assertTrue(ValidarRegistro.ValidarDatos("65", "16589741B", "Española"));
	}

	@Test
	void CP3() {
		assertFalse(ValidarRegistro.ValidarDatos("17", "16589741B", "Española"));
	}

	@Test
	void CP4() {
		assertFalse(ValidarRegistro.ValidarDatos("66", "16589741B", "Española"));
	}

	@Test
	void CP5() {
		assertFalse(ValidarRegistro.ValidarDatos("AA", "16589741B", "Española"));
	}

	@Test
	void CP6() {
		assertFalse(ValidarRegistro.ValidarDatos("18", "12345F", "Española"));
	}

	@Test
	void CP7() {
		assertFalse(ValidarRegistro.ValidarDatos("18", "123456789F", "Española"));
	}

	@Test
	void CP8() {
		assertFalse(ValidarRegistro.ValidarDatos("18", "asd1234F", "Española"));
	}

	@Test
	void CP9() {
		assertFalse(ValidarRegistro.ValidarDatos("18", "123456789", "Española"));
	}

	@Test
	void CP10(){
		assertFalse(ValidarRegistro.ValidarDatos("18", "16589741B", "Francesa"));
	}
}