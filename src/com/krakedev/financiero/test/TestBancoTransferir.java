package com.krakedev.financiero.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBancoTransferir {

	public static void main(String[] args) {
		Banco banco = new Banco();
		Cuenta c1 = banco.crearCuenta(new Cliente("1712345678", "Dimas", "Demon"));
		Cuenta c2 = banco.crearCuenta(new Cliente("1798765432", "Ana", "Perez"));

		banco.depositar(100, c1);
		System.out.println("Saldo origen antes: " + c1.getSaldoActual()); // 100
		System.out.println("Saldo destino antes: " + c2.getSaldoActual()); // 0

		System.out.println("Transferir 40: " + banco.transferir(40, c1, c2)); // true
		System.out.println("Saldo origen despues: " + c1.getSaldoActual()); // 60
		System.out.println("Saldo destino despues: " + c2.getSaldoActual()); // 40

		System.out.println("Transferir 1000: " + banco.transferir(1000, c1, c2)); // false, no hay saldo
		System.out.println("Saldo origen: " + c1.getSaldoActual()); // sigue 60
		System.out.println("Saldo destino: " + c2.getSaldoActual()); // sigue 40
	}

}