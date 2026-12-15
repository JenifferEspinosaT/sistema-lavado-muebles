package com.proyecto.lavado;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LavadoApplicationTests {

	@Test
	void contextLoads() {
		Cliente nuevo=new cliente();
		nuevo.setNombre("Jeniffer");
	}

}
