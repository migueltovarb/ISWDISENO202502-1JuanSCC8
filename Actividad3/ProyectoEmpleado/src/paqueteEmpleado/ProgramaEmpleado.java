package paqueteEmpleado;

public class ProgramaEmpleado {
    public static void main(String[] args) {
        
        Empleado emp1 = new Empleado(1, "Juan", "Pérez", 2000);

        System.out.println("ID: " + emp1.getID());
        System.out.println("Nombre: " + emp1.getName());
        System.out.println("Salario mensual: " + emp1.getSalary());
        System.out.println("Salario anual: " + emp1.getAnnualSalary());

        emp1.raiseSalary(10);
        System.out.println("Nuevo salario (después del aumento): " + emp1.getSalary());

        System.out.println(emp1);
    }
}
