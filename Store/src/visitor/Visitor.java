package visitor;

import products.Book;
import products.Clothing;
import products.Electronics;

/**
 * Interface Visitor: declara un método visit para cada tipo concreto de
 * Product. Añadir un nuevo tipo de producto requiere añadir otro método visit
 * aquí (trade-off clásico del patrón Visitor).
 */
public interface Visitor {
	void visit(Book book);

	void visit(Clothing clothing);

	void visit(Electronics electronics);
}