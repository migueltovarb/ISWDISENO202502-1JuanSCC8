package paqueteCuenta;

public class ProgramaCuenta {

	    public static void main(String[] args) {
	       
	    	Cuenta acc1 = new Cuenta("A101", "Juan", 500);
	    	Cuenta acc2 = new Cuenta("A102", "Maria");

	        System.out.println(acc1);
	        System.out.println(acc2);

	        acc2.credit(200);
	        System.out.println("Después de acreditar 200 a Maria: " + acc2);

	        acc1.debit(100);
	        System.out.println("Después de debitar 100 a Juan: " + acc1);

	        acc1.debit(1000);

	        acc1.transferTo(acc2, 300);
	        System.out.println("Después de transferir 300 de Juan a Maria:");
	        System.out.println(acc1);
	        System.out.println(acc2);
	    }
	}