package observer;

import lote.Lote;

public class Barista implements Observer {
	private String nombre;
	private String id;

	public Barista(String nombre, String id) {
		this.nombre = nombre;
		this.id = id;
	}

	// metodo que notifica la creación de un nuevo lote
	public void update(Lote lote) {
		System.out.println(" Notificación para Barista " + nombre + " (" + id + "):\nNuevo lote disponible:\n" + lote);
	}
}