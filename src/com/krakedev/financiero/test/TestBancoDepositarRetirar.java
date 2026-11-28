package com.krakedev.financiero.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBancoDepositarRetirar {

	@Test
	public void testDepositarValido() {
		Banco banco = new Banco();
		Cuenta c = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		assertTrue(banco.depositar(100, c));
		assertEquals(100, c.getSaldoActual());
	}

	@Test
	public void testDepositarInvalido() {
		Banco banco = new Banco();
		Cuenta c = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		assertFalse(banco.depositar(0, c));
		assertFalse(banco.depositar(-50, c));
		assertEquals(0, c.getSaldoActual());
	}

	@Test
	public void testRetirarValido() {
		Banco banco = new Banco();
		Cuenta c = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		banco.depositar(100, c);
		assertTrue(banco.retirar(30, c));
		assertEquals(70, c.getSaldoActual());
	}

	@Test
	public void testRetirarSaldoInsuficiente() {
		Banco banco = new Banco();
		Cuenta c = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		banco.depositar(50, c);
		assertFalse(banco.retirar(100, c));
		assertEquals(50, c.getSaldoActual());
	}
}