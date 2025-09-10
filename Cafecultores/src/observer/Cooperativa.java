package observer;

import java.util.ArrayList;
import java.util.List;
import lote.Lote;

//clase que gestiona la suscripciones de los baristas y de enviar notificaciones cuando hay nuevos lotes
public class Cooperativa implements Subject {
	private List<Observer> observers = new ArrayList<>();

	public void addObserver(Observer o) {
		observers.add(o);
	}

	public void removeObserver(Observer o) {
		observers.remove(o);
	}

	public void notifyObservers(Lote lote) {
		for (Observer o : observers) {
			o.update(lote);
		}
	}

	public void registrarLote(Lote lote) {
		System.out.println("Se ha registrado un nuevo lote en la cooperativa.");
		notifyObservers(lote);
	}
}