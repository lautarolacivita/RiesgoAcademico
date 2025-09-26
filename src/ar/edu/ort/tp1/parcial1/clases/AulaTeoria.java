package ar.edu.ort.tp1.parcial1.clases;

import java.util.ArrayList;

public class AulaTeoria extends Aula {

	private int horasDictadas;

	public AulaTeoria(String codigo, int cantidadInscriptos, ArrayList<Double> notas, int horasDictadas) {
		super(codigo, cantidadInscriptos, notas);
		this.horasDictadas = horasDictadas;
	}
	@Override
	boolean estaEnAlerta() {
		return (promedioNotas() < 7 && horasDictadas < 20);
	}
	
	public void mostrar() {
		System.out.println("Horas dictadas " + horasDictadas);
	}
}
