package visitor;

import products.Book;
import products.Clothing;
import products.Electronics;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Visitor que aplica descuentos por categoría y muestra el precio con
 * descuento. Las tasas de descuento están encapsuladas aquí para facilitar
 * cambios y pruebas.
 */
public class VisitorDiscount implements Visitor {

	// Tasas de descuento por categoría (pueden venir de config).
	private final double bookDiscount = 0.10; // 10%
	private final double clothingDiscount = 0.25; // 25%
	private final double electronicsDiscount = 0.15; // 15%

	private final NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

	public void visit(Book book) {
		double original = book.getPrice();
		double discounted = roundTwoDecimals(original * (1 - bookDiscount));
		System.out.printf("Descuento para Libro '%s' (autor: %s): %s -> %s%n", book.getName(), book.getAuthor(),
				nf.format(original), nf.format(discounted));
	}

	public void visit(Clothing clothing) {
		double original = clothing.getPrice();
		double discounted = roundTwoDecimals(original * (1 - clothingDiscount));
		System.out.printf("Descuento para Ropa '%s' (talla: %s): %s -> %s%n", clothing.getName(), clothing.getSize(),
				nf.format(original), nf.format(discounted));
	}

	public void visit(Electronics electronics) {
		double original = electronics.getPrice();
		double discounted = roundTwoDecimals(original * (1 - electronicsDiscount));
		System.out.printf("Descuento para Electrónica '%s' (marca: %s): %s -> %s%n", electronics.getName(),
				electronics.getBrand(), nf.format(original), nf.format(discounted));
	}

	private double roundTwoDecimals(double value) {
		return Math.round(value * 100.0) / 100.0;
	}
}
