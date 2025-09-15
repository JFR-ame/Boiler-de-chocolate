package main;

import boiler.Chocolate_Boiler;

public class Main {
	public static void main(String[] args) {
		Chocolate_Boiler boiler = Chocolate_Boiler.getInstancia();

		boiler.llenar(); // llenar con mezcla
		boiler.mezclar(); // mezclar
		boiler.vaciar(); // vaciar
	}
}
