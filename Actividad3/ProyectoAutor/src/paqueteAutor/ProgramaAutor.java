package paqueteAutor;

public class ProgramaAutor {
	
	    public static void main(String[] args) {
	       
	        Autor autor1 = new Autor("Gabriel García Márquez", "gabo@mail.com", 'm');

	        System.out.println("Nombre: " + autor1.getName());
	        System.out.println("Email: " + autor1.getEmail());
	        System.out.println("Género: " + autor1.getGender());

	        autor1.setEmail("realismo.magico@mail.com");
	        System.out.println("Nuevo email: " + autor1.getEmail());

	        System.out.println(autor1);
	    }
	}