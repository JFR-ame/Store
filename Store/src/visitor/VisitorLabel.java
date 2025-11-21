package visitor;

import products.Book;
import products.Clothing;
import products.Electronics;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Visitor que genera y muestra la etiqueta (nombre, categoría y precio). Se
 * encarga exclusivamente de formatear la etiqueta, sin alterar el producto.
 */
public class VisitorLabel implements Visitor {

	private final NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

	public void visit(Book book) {
		System.out.println(generateLabel(book.getName(), book.getCategory(), nf.format(book.getPrice())));
	}

	public void visit(Clothing clothing) {
		System.out.println(generateLabel(clothing.getName(), clothing.getCategory(), nf.format(clothing.getPrice())));
	}

	public void visit(Electronics electronics) {
		System.out.println(
				generateLabel(electronics.getName(), electronics.getCategory(), nf.format(electronics.getPrice())));
	}

	private String generateLabel(String name, String category, String priceFormatted) {
		return String.format("--- ETIQUETA ---%nProducto: %s%nCategoría: %s%nPrecio: %s%n----------------", name,
				category, priceFormatted);
	}
}