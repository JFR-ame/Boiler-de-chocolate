package boiler;

public class Chocolate_Boiler {
	private static Chocolate_Boiler instancia;
//estados
	private boolean vacio;
	private boolean resistenciaencendida;

//constructor
	private Chocolate_Boiler() {
		vacio = true;
		resistenciaencendida = false;
	}

	public static Chocolate_Boiler getInstancia() {
		if (instancia == null) {
			instancia = new Chocolate_Boiler();
		}
		return instancia;

	}

// metodos del boiler
	public void llenar() {
		if (vacio && !resistenciaencendida) {
			vacio = false; // el boiler ahora esta lleno debidoal metodo
			System.out.println("Boiler lleno con mezcla de chocolate y leche.");
		} else {
			System.out.println("No se puede llenar: o ya está lleno o la resistencia está encendida.");
		}
	}

	public void mezclar() {
		if (!vacio && !resistenciaencendida) {
			System.out.println("Iniciando proceso de mezcla...");
			resistenciaencendida = true; // encendemos resistencia para mezclar
		} else {
			System.out.println("No se puede mezclar, condiciones inválidas.");
		}
	}

	public void vaciar() {
		if (!vacio && resistenciaencendida) {
			vacio = true;
			resistenciaencendida = false;
			System.out.println("Boiler vaciado correctamente.");
		} else {
			System.out.println("No se puede vaciar, condiciones inválidas.");
		}
	}

}
