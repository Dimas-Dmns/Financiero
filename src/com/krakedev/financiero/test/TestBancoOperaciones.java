package com.krakedev.financiero.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBancoOperaciones {

	public static void main(String[] args) {
		Banco banco = new Banco();
		Cliente cli = new Cliente("1712345678", "Dimas", "Demon");
		Cuenta c1 = banco.crearCuenta(cli);

		System.out.println("Deposito 100: " + banco.depositar(100, c1)); // true
		System.out.println("Saldo: " + c1.getSaldoActual()); // 100

		System.out.println("Deposito -50: " + banco.depositar(-50, c1)); // false
		System.out.println("Saldo: " + c1.getSaldoActual()); // sigue 100

		System.out.println("Retiro 30: " + banco.retirar(30, c1)); // true
		System.out.println("Saldo: " + c1.getSaldoActual()); // 70

		System.out.println("Retiro 1000: " + banco.retirar(1000, c1)); // false, no hay plata
		System.out.println("Saldo: " + c1.getSaldoActual()); // sigue 70
	}

}