package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBancoCrearCuenta {

	@Test
	public void testCrearCuentasConsecutivas() {
		Banco banco = new Banco();
		Cliente cliente = new Cliente("1712345678", "Dimas", "Demon");

		Cuenta c1 = banco.crearCuenta(cliente);
		Cuenta c2 = banco.crearCuenta(cliente);

		assertEquals("1000", c1.getId());
		assertEquals("1001", c2.getId());
		assertEquals("A", c1.getTipo());
		assertEquals(cliente, c1.getPropietario());
	}
}