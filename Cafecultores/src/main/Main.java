package main;

import observer.Cooperativa;
import observer.Barista;
import lote.Lote;

public class Main {
	public static void main(String[] args) {
		// crear cooperativa
		Cooperativa coop = new Cooperativa();
		// crear baristas
		Barista b1 = new Barista("Ana", "B001");
		Barista b2 = new Barista("Luis", "B002");
//suscripcion de los baristas
		coop.addObserver(b1);
		coop.addObserver(b2);
//adicionar lotes
		Lote lote1 = new Lote("Bourbón Rosado", "Notas de frutos rojos, moras, caramelo, acidez media",
				"Acevedo, Huila", "1250 msnm", "Juanito Alimaña", 40);

		coop.registrarLote(lote1);
//eliminar suscripcion
		coop.removeObserver(b2);

		Lote lote2 = new Lote("Geisha", "Notas florales, jazmín, miel y cítricos", "Génova, Quindío", "1800 msnm",
				"Pedro Picapiedra", 25);

		coop.registrarLote(lote2);
	}
}