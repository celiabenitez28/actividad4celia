package Actividad4;

public class Main {

	public static void main(String[] args) {

		// PERSONA1
		Cliente Cliente1 = new Cliente("Celia", "Benitez", 1127495677, "celiabee@gmail.com", "avenida general", "caba",
				1427, 222, 'C', "VISA", 12313, "gold");

		Cliente1.setDeudaTarjeta(15000);
		Cliente1.setSaldoEnCuenta(80000);
		Cliente1.cobroMantenimiento();
		Cliente1.InterésporAhorros();
		System.out.println("Nombre cliente: " + Cliente1.getNombre() + " Tu saldo es: $" + Cliente1.getSaldoEnCuenta());
		Cliente1.CierreMes();
		Cliente1.MostrarResumen();
	}

}
