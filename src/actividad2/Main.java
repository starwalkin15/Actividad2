package actividad2;

public class Main {

	public static void main(String[] args) {
		Automovil auto1 = new Automovil();
		
		auto1.marca = "BMW";
		auto1.modelo = "23";
		auto1.nombreDuenio = "Miguelin";
		
		auto1.llenarTanque();
		auto1.encender();
		auto1.avanzar();
		auto1.abrirPuertas();
		auto1.mostrarDatos();
	}

}

