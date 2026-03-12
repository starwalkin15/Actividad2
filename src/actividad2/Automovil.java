package actividad2;

public class Automovil {
	String marca;
	String modelo;
	String nombreDuenio;

	boolean estaEncendido;
	boolean estaAbierto;
	boolean estaVacio = true;

	int kilometraje = 0;
	int nivelCombustible = 0;
	
//	public void ingresarDatos() {
//	marca ="BMW";
//	modelo = "23";
//	nombreDuenio = "Marcelino";
//	}

	public void llenarTanque() {
		estaVacio = false;
		nivelCombustible = 100;

	}

	public void encender() {
		if (estaVacio || nivelCombustible == 0) {
			System.err.println("ERROR: no hay combustible");
		} else {
			System.out.println("Auto encendido");
			estaEncendido = true;
		}

	}

	public void avanzar() {
		if (estaEncendido && !estaVacio) {
			kilometraje += 10;
			nivelCombustible -= 20;

			System.out.println("Avanzaste" + kilometraje + "km");
		} else {
			System.err.println("NO pude avanzar");

		}

	}	public void abrirPuertas() {
		if(estaEncendido ==false ) {
			System.out.println("Abriendo puertas");
		}
		else {
		System.err.println("No se puede abrir las puertas");
		}
	}
	public String mostrarDatos() {
		return "Automovil [marca=" + marca + ", modelo=" + modelo + ", nombreDuenio=" + nombreDuenio
				+ ", estaEncendido=" + estaEncendido + ", estaAbierto=" + estaAbierto + ", estaVacio=" + estaVacio
				+ ", kilometraje=" + kilometraje + ", nivelCombustible=" + nivelCombustible + "]";
	}


		

	}


