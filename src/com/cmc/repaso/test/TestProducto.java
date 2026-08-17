package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Producto;

public class TestProducto {

	public static void main(String[] args) {

		Producto prod1 = new Producto("Laptop", 1000);

		System.out.println("Nombre: " + prod1.getNombre());
		System.out.println("Precio inicial: " + prod1.getPrecio());

		prod1.setPrecio(-850);

		System.out.println("Precio despues descuento promocional: " + prod1.getPrecio());
		double precioPromo = prod1.calcularPrecioPromo(10);

		System.out.println("Precio con 10% de descuento: " + precioPromo);
	}
}