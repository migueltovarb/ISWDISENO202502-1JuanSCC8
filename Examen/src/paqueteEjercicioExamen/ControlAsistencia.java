package paqueteEjercicioExamen;
import java.util.Scanner;

public class ControlAsistencia {
	
    private static final int DIAS_SEMANA = 5;
    private static final int NUM_ESTUDIANTES = 4;
    private char[][] asistencia = new char[NUM_ESTUDIANTES][DIAS_SEMANA];
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ControlAsistencia app = new ControlAsistencia();
        app.menu();
    }

    private void registrarAsistencia() {
        System.out.println("Registro de asistencia (P = presente, A = ausente):");

        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            for (int j = 0; j < DIAS_SEMANA; j++) {
                char input;
                do {
                    System.out.print("Estudiante " + (i + 1) + ", Día " + (j + 1) + ": ");
                    input = scanner.next().toUpperCase().charAt(0);
                } while (input != 'P' && input != 'A');
                asistencia[i][j] = input;
            }
        }
    }

    private void verAsistenciaIndividual() {
        System.out.print("Ingrese el número del estudiante (1 a " + NUM_ESTUDIANTES + "): ");
        int estudiante = scanner.nextInt() - 1;
        if (estudiante >= 0 && estudiante < NUM_ESTUDIANTES) {
            System.out.print("Asistencia del Estudiante " + (estudiante + 1) + ": ");
            for (int j = 0; j < DIAS_SEMANA; j++) {
                System.out.print(asistencia[estudiante][j] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Número inválido.");
        }
    }

    private void verResumenGeneral() {
        System.out.println("Resumen General:");
        int[] totalAsistencias = new int[NUM_ESTUDIANTES];
        int[] ausenciasPorDia = new int[DIAS_SEMANA];

        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            int contador = 0;
            for (int j = 0; j < DIAS_SEMANA; j++) {
                if (asistencia[i][j] == 'P') {
                    contador++;
                } else {
                    ausenciasPorDia[j]++;
                }
            }
            totalAsistencias[i] = contador;
        }

        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + totalAsistencias[i] + " asistencias");
        }

        System.out.print("Estudiantes con asistencia perfecta: ");
        boolean encontrado = false;
        for (int i = 0; i < NUM_ESTUDIANTES; i++) {
            if (totalAsistencias[i] == DIAS_SEMANA) {
                System.out.print((i + 1) + " ");
                encontrado = true;
            }
        }
        if (!encontrado) System.out.print("Ninguno");
        System.out.println();

        
        int maxAusencias = 0;
        for (int j = 0; j < DIAS_SEMANA; j++) {
            if (ausenciasPorDia[j] > maxAusencias) {
                maxAusencias = ausenciasPorDia[j];
            }
        }

        System.out.print("Día(s) con mayor número de ausencias: ");
        for (int j = 0; j < DIAS_SEMANA; j++) {
            if (ausenciasPorDia[j] == maxAusencias) {
                System.out.print((j + 1) + " ");
            }
        }
        System.out.println();
    }

    private void menu() {
        boolean continuar = true;
        registrarAsistencia();

        while (continuar) {
            System.out.println("\n Menú de Opciones:");
            System.out.println("1. Ver asistencia individual");
            System.out.println("2. Ver resumen general");
            System.out.println("3. Volver a registrar");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    verAsistenciaIndividual();
                    break;
                case 2:
                    verResumenGeneral();
                    break;
                case 3:
                    registrarAsistencia();
                    break;
                case 4:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        System.out.println("Programa finalizado.");
    }
}
