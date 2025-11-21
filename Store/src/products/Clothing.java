package products;

import visitor.Visitor;

/**
 * Producto: Ropa
 */
public class Clothing implements Product {
	private final String name;
	private final double price;
	private final String size; // ej. S, M, L

	/**
	 * Constructor de Clothing. name nombre de la prenda price precio size talla
	 */
	public Clothing(String name, double price, String size) {
		this.name = name;
		this.price = price;
		this.size = size;
	}

	public void accept(Visitor visitor) {
		visitor.visit(this);
	}

	// getters

	public String getName() {
		return name;
	}

	public String getCategory() {
		return "Ropa";
	}

	public double getPrice() {
		return price;
	}

	public String getSize() {
		return size;
	}
}