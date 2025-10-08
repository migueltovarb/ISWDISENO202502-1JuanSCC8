package paqueteSistemaVeterinaria;

public class Programa {
    public static void main(String[] args) {
       
        Veterinaria veterinaria = new Veterinaria();

        Dueño dueño1 = new Dueño("Juan Pérez", 123456789, 987654321);
        Dueño dueño2 = new Dueño("Ana Gómez", 987654321, 123456789);
        
        Mascota mascota1 = new Mascota("Fido", "Perro", 5);
        Mascota mascota2 = new Mascota("Mimi", "Gato", 3);

        veterinaria.registrarDueño(dueño1);
        veterinaria.registrarDueño(dueño2);

        veterinaria.registrarMascota(mascota1);
        veterinaria.registrarMascota(mascota2);

        dueño1.agregarMascota(mascota1);
        dueño2.agregarMascota(mascota2);

        Controles control1 = new Controles("2025-10-08", "Chequeo general", "Todo en orden");
        control1.agregarMascota(mascota1);
        control1.agregarMascota(mascota2);

        veterinaria.registrarControles(control1);

        System.out.println("Dueños registrados:");
        for (Controles d : veterinaria.getControles()) {
            System.out.println(d.getNombre());
        }

        System.out.println("\nMascotas registradas:");
        for (Mascota m : veterinaria.getMascotas()) {
            System.out.println(m.getNombre());
        }

        System.out.println("\nControles registrados:");
        for (Controles c : veterinaria.getControles()) {
            System.out.println(c.getFecha() + " - " + c.getTipoControl());
        }
    }
}
