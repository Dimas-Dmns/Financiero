package com.krakedev.financiero.test;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;
import com.krakedev.financiero.servicios.Banco;

public class TestBanco {

	public static void main(String[] args) {
		Banco banco = new Banco();
		Cliente cli1 = new Cliente("1712345678", "Dimas", "Demon");

		Cuenta c1 = banco.crearCuenta(cli1);
		Cuenta c2 = banco.crearCuenta(cli1);

		c1.imprimir();
		System.out.println("--------------");
		c2.imprimir();
	}

}