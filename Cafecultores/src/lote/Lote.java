package lote;

public class Lote {
	private String varietal;
	private String notas;
	private String origen;
	private String altura;
	private String productor;
	private int cantidad;
//constructor

	public Lote(String varietal, String notas, String origen, String altura, String productor, int cantidad) {
		this.varietal = varietal;
		this.notas = notas;
		this.origen = origen;
		this.altura = altura;
		this.productor = productor;
		this.cantidad = cantidad;
	}

	// información del lote
	public String toString() {
		return "Varietal: " + varietal + "\nNotas: " + notas + "\nOrigen: " + origen + "\nAltura: " + altura
				+ "\nProductor: " + productor + "\nCantidad: " + cantidad + " lbs\n";
	}
}
