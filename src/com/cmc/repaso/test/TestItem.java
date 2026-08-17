package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class TestItem {

	public static void main(String[] args) {

		Item item1 = new Item();

		item1.setNombre("Laptop");
		item1.setProductosActuales(20);

		System.out.println("DATOS INICIALES");
		item1.imprimir();

		item1.vender(5);

		System.out.println("\nDESPUES DE VENDER 5");
		item1.imprimir();

		item1.devolver(2);

		System.out.println("\nDESPUES DE DEVOLVER 2");
		item1.imprimir();

		System.out.println("\n=====================\n");

		Item item2 = new Item();

		item2.setNombre("Mouse");
		item2.setProductosActuales(20);

		System.out.println("DATOS INICIALES");
		item2.imprimir();

		item2.vender(8);

		System.out.println("\nDESPUES DE VENDER 8");
		item2.imprimir();

		item2.devolver(3);

		System.out.println("\nDESPUES DE DEVOLVER 3");
		item2.imprimir();

	}

}