package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Validacion;

public class TestValidacion {

	public static void main(String[] args) {

		Validacion val = new Validacion();

		System.out.println("Monto 100:");
		System.out.println(val.validarMonto(100));

		System.out.println("Monto 0:");
		System.out.println(val.validarMonto(0));

		System.out.println("Monto -50:");
		System.out.println(val.validarMonto(-50));
	}
}