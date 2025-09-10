package observer;

import lote.Lote;

//interfaz del sujeto observado
public interface Subject {
	void addObserver(Observer o);

	void removeObserver(Observer o);

	void notifyObservers(Lote lote);
}