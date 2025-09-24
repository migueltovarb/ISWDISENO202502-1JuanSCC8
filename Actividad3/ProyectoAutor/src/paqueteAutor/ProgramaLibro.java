package paqueteAutor;

public class ProgramaLibro {
	
	    public static void main(String[] args) {
	        // Creamos un autor
	        Autor autor = new Autor("Gabriel García Márquez", "gabo@mail.com", 'm');

	        // Creamos libros con diferentes constructores
	        Libro libro1 = new Libro("Cien años de soledad", autor, 120000);
	        Libro libro2 = new Libro("El amor en los tiempos del cólera", autor, 95000, 10);

	        // Probar getters
	        System.out.println("Nombre libro1: " + libro1.getName());
	        System.out.println("Autor libro1: " + libro1.getAuthor());
	        System.out.println("Precio libro1: " + libro1.getPrice());

	        // Cambiar precio y cantidad
	        libro1.setPrice(130000);
	        libro1.setQty(5);

	        // Usar toString
	        System.out.println(libro1);
	        System.out.println(libro2);
	    }
	}