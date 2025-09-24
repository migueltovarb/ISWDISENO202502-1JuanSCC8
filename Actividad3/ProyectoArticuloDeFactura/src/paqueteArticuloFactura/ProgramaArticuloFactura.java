package paqueteArticuloFactura;

public class ProgramaArticuloFactura {
	
	    public static void main(String[] args) {
	        // Crear un ítem de factura
	    	ArticuloFactura item1 = new ArticuloFactura("A101", "Mouse Gamer", 3, 25.5);

	        // Mostrar datos con getters
	        System.out.println("ID: " + item1.getID());
	        System.out.println("Descripción: " + item1.getDesc());
	        System.out.println("Cantidad: " + item1.getQty());
	        System.out.println("Precio unitario: " + item1.getUnitPrice());
	        System.out.println("Total: " + item1.getTotal());

	        // Modificar cantidad y precio
	        item1.setQty(5);
	        item1.setUnitPrice(30.0);
	        System.out.println("\nDespués de actualizar:");
	        System.out.println("Cantidad: " + item1.getQty());
	        System.out.println("Precio unitario: " + item1.getUnitPrice());
	        System.out.println("Nuevo total: " + item1.getTotal());

	        // Usar toString()
	        System.out.println(item1);
	    }
	}