package products;

import visitor.Visitor;

/**
 * Producto: Electrónica
 */
public class Electronics implements Product {
	private final String name;
	private final double price;
	private final String brand;

	/**
	 * Constructor de Electronics. name nombre del producto price precio brand marca
	 */
	public Electronics(String name, double price, String brand) {
		this.name = name;
		this.price = price;
		this.brand = brand;
	}

	
	public void accept(Visitor visitor) {
		visitor.visit(this);
	}

	// getters

	public String getName() {
		return name;
	}

	
	public String getCategory() {
		return "Electrónica";
	}

	
	public double getPrice() {
		return price;
	}

	public String getBrand() {
		return brand;
	}
}