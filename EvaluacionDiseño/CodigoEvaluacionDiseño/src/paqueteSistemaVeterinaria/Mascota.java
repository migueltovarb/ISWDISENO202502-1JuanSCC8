package paqueteSistemaVeterinaria;
import java.util.ArrayList;

public class Mascota {
    private String nombre;
    private String especie;
    private int edad;
    private ArrayList<Dueño> dueños;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.dueños = new ArrayList<>();
    }

    public void agregarDueño(Dueño dueño) {
        this.dueños.add(dueño);
    }

    public ArrayList<Dueño> getDueños() {
        return this.dueños;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
