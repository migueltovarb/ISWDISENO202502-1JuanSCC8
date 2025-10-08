package paqueteSistemaVeterinaria;
import java.util.ArrayList;

public class Controles {
    private String fecha;
    private String tipoControl;
    private String observaciones;
    private ArrayList<Mascota> mascotas;

    public Controles(String fecha, String tipoControl, String observaciones) {
        this.fecha = fecha;
        this.tipoControl = tipoControl;
        this.observaciones = observaciones;
        this.mascotas = new ArrayList<>();
    }

    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);
    }

    public ArrayList<Mascota> getMascotas() {
        return this.mascotas;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getTipoControl() {
        return tipoControl;
    }

    public void setTipoControl(String tipoControl) {
        this.tipoControl = tipoControl;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

	public char[] getNombre() {
		return null;
	}
}
