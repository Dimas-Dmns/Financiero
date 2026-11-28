package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBancoTransferirJUnit {

	@Test
	public void testTransferirExitosa() {
		Banco banco = new Banco();
		Cuenta origen = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		Cuenta destino = banco.crearCuenta(new Cliente("1798765432", "Ana", "Perez"));
		banco.depositar(100, origen);

		assertTrue(banco.transferir(40, origen, destino));
		assertEquals(60, origen.getSaldoActual());
		assertEquals(40, destino.getSaldoActual());
	}

	@Test
	public void testTransferirSaldoInsuficiente() {
		Banco banco = new Banco();
		Cuenta origen = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		Cuenta destino = banco.crearCuenta(new Cliente("1798765432", "Ana", "Perez"));
		banco.depositar(50, origen);

		assertFalse(banco.transferir(100, origen, destino));
		assertEquals(50, origen.getSaldoActual());
		assertEquals(0, destino.getSaldoActual());
	}
}