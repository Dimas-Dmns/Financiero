package com.krakedev.financiero.servicios;

import com.krakedev.financiero.entidades.Cliente;
import com.krakedev.financiero.entidades.Cuenta;

public class Banco {

	private int ultimoCodigo; 

	public Banco() {
		this.ultimoCodigo = 1000;
	}

	public int getUltimoCodigo() {
		return ultimoCodigo;
	}

	public void setUltimoCodigo(int ultimoCodigo) {
		this.ultimoCodigo = ultimoCodigo;
	}

	/**
	 * @param cliente: el dueno de la cuenta
	 * @return la Cuenta creada
	 */
	public Cuenta crearCuenta(Cliente cliente) {
		// 1. Convertir el numero a String: 1000 -> "1000"
		String codigoStr = ultimoCodigo + "";

		// 2. Incrementar para la proxima cuenta: 1000 -> 1001
		ultimoCodigo = ultimoCodigo + 1;

		// 3. Crear la cuenta con ese ID
		Cuenta nuevaCuenta = new Cuenta(codigoStr);

		// 4. Asignar el cliente recibido como propietario
		nuevaCuenta.setPropietario(cliente);

		// 5. Retornar la cuenta creada
		return nuevaCuenta;
	}
}