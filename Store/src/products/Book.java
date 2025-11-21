package products;

import visitor.Visitor;

/**
 * Producto: Libro
 */
public class Book implements Product {
	private final String name;
	private final double price;
	private final String author;

	/**
	 * Constructor de Book.
	 *
	 * name nombre del libro price precio en la moneda local author autor del libro
	 */
	public Book(String name, double price, String author) {
		this.name = name;
		this.price = price;
		this.author = author;
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
	}

	// getters

	public String getName() {
		return name;
	}

	public String getCategory() {
		return "Libro";
	}

	public double getPrice() {
		return price;
	}

	public String getAuthor() {
		return author;
	}
}