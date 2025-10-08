package paqueteSistemaVeterinaria;
import java.util.ArrayList;

public class Dueño {
    private String nombre;
    private double documento;
    private double telefono;
    private ArrayList<Mascota> mascotas;

    public Dueño(String nombre, double documento, double telefono) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.mascotas = new ArrayList<>();
    }

    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);
    }

    public ArrayList<Mascota> getMascotas() {
        return this.mascotas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDocumento() {
        return documento;
    }

    public void setDocumento(double documento) {
        this.documento = documento;
    }

    public double getTelefono() {
        return telefono;
    }

    public void setTelefono(double telefono) {
        this.telefono = telefono;
    }
}
