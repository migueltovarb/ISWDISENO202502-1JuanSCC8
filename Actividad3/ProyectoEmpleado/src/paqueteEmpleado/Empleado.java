package paqueteEmpleado;

public class Empleado {
   
    private int id;
    private String firstName;
    private String lastName;
    private int salary;

    // Constructor
    public Empleado(int id, String firstName, String lastName, int salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
    }

    // Métodos getters
    public int getID() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    // Retorna "firstName lastName"
    public String getName() {
        return firstName + " " + lastName;
    }

    public int getSalary() {
        return salary;
    }

    // Setter
    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Salario anual
    public int getAnnualSalary() {
        return salary * 12;
    }

    // Aumentar salario en porcentaje y devolver nuevo salario
    public int raiseSalary(int percent) {
        salary += (salary * percent) / 100;
        return salary;
    }

    // toString()
    @Override
    public String toString() {
        return "Employee[id=" + id + ",name=" + getName() + ",salary=" + salary + "]";
    }
}
