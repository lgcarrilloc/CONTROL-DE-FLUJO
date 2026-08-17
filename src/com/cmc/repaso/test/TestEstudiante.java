package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class TestEstudiante {

	public static void main(String[] args) {

		Estudiante est1 = new Estudiante("Luis Carrillo");
		est1.calificar(9.3);

		System.out.println("Nombre: " + est1.getNombre());
		System.out.println("Nota: " + est1.getNota());
		System.out.println("Resultado: " + est1.getResultado());

		System.out.println("------------------");

		Estudiante est2 = new Estudiante("Maria Estrada");
		est2.calificar(7.45);

		System.out.println("Nombre: " + est2.getNombre());
		System.out.println("Nota: " + est2.getNota());
		System.out.println("Resultado: " + est2.getResultado());

	}

}