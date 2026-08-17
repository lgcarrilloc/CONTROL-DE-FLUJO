package com.cmc.repaso.entidades;

public class Producto {

	private String nombre;
	private double precio;

	public Producto(String nombre, double precio) {
		this.nombre = nombre;
		this.precio = precio;
	}

	public void setPrecio(double precio) {
		if (precio < 0) {
			this.precio = precio * -1;
		} else {
			this.precio = precio;
		}
	}

	public double calcularPrecioPromo(double porcentajeDescuento) {
		double descuento;
		double precioFinal;
		descuento = precio * porcentajeDescuento / 100;
		precioFinal = precio - descuento;

		return precioFinal;
	}

	public String getNombre() {
		return nombre;
	}

	public double getPrecio() {
		return precio;
	}
}