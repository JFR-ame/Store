package products;

import visitor.Visitor;

/**
 * Interfaz base para todos los productos de la tienda. Define el método accept
 * para permitir visitantes (Visitor).
 */
public interface Product {
	/**
	 * Permite que un visitor opere sobre este producto. visitor visitor que hará la
	 * operación
	 */
	void accept(Visitor visitor);

	String getName();

	String getCategory();

	double getPrice();
}