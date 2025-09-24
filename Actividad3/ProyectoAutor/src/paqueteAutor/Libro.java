package paqueteAutor;

public class Libro {
	    // Atributos
	    private String name;
	    private Autor autor;  // relación con Author
	    private double price;
	    private int qty = 0;

	    // Constructor con qty por defecto (0)
	    public Libro(String name, Autor author, double price) {
	        this.name = name;
	        this.autor = author;
	        this.price = price;
	    }

	    // Constructor con qty especificado
	    public Libro(String name, Autor autor, double price, int qty) {
	        this.name = name;
	        this.autor = autor;
	        this.price = price;
	        this.qty = qty;
	    }

	    // Getters
	    public String getName() {
	        return name;
	    }

	    public Autor getAuthor() {
	        return autor;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public int getQty() {
	        return qty;
	    }

	    // Setters
	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public void setQty(int qty) {
	        this.qty = qty;
	    }

	    // toString() -> reusa Author.toString()
	    @Override
	    public String toString() {
	        return "Libro[nombre=" + name + "," + autor.toString() + ",precio=" + price + ",qty=" + qty + "]";
	    }
	}