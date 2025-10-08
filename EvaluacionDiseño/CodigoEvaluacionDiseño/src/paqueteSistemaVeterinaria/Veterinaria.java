package paqueteSistemaVeterinaria;
import java.util.ArrayList;


public class Veterinaria {
	    private ArrayList<Dueño> dueños;
	    private ArrayList<Mascota> mascotas;
	    private ArrayList<Controles> controles;

	    public Veterinaria() {
	        this.dueños = new ArrayList<>();
	        this.mascotas = new ArrayList<>();
	        this.controles = new ArrayList<>();
	    }

	    public void registrarDueño(Dueño dueño) {
	        this.dueños.add(dueño);
	    }

	    public void registrarMascota(Mascota mascota) {
	        this.mascotas.add(mascota);
	    }

	    public void registrarControles(Controles control) {
	        this.controles.add(control);
	    }

	    public ArrayList<Mascota> getMascotas() {
	        return mascotas;
	    }

	    public ArrayList<Controles> getControles() {
	        return controles;
	    }
	}

