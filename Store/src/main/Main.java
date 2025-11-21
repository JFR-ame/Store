package main;

import products.*;
import visitor.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Main que demuestra el uso del patrón Visitor con una lista de
 * productos.
 */
public class Main {
	public static void main(String[] args) {
		// Creamos algunos productos (datos de ejemplo)
		List<Product> inventory = new ArrayList<>();
		inventory.add(new Book("El Quijote", 45000.0, "Miguel de Cervantes"));
		inventory.add(new Clothing("Camiseta básica", 35000.0, "M"));
		inventory.add(new Electronics("Audífonos Bluetooth", 120000.0, "Acme"));

		// Creamos visitantes
		Visitor discountVisitor = new VisitorDiscount();
		Visitor labelVisitor = new VisitorLabel();

		// Aplicar visitante de etiqueta a todos los productos
		System.out.println("=== Generando etiquetas ===");
		for (Product p : inventory) {
			p.accept(labelVisitor);
			System.out.println();
		}

		// Aplicar visitante de descuento a todos los productos
		System.out.println("=== Aplicando descuentos ===");
		for (Product p : inventory) {
			p.accept(discountVisitor);
		}
	}
}