package ar.edu.ort.tp1.parcial1.clases;

import java.util.ArrayList;

public abstract class Aula {

	private String codigo;
	private int cantidadInscriptos;
	private ArrayList<Double> notas;

	public Aula(String codigo, int cantidadInscriptos, ArrayList<Double> notas) {

		this.codigo = codigo;
		this.cantidadInscriptos = cantidadInscriptos;
		this.notas = notas;
	}

	public boolean igualCodigo(String codigo) {

		return this.codigo == codigo;
	}

	abstract boolean estaEnAlerta();

	public double promedioNotas() {
		double suma = 0;
		for (Double n : notas) {
			suma += n;
		}
		return Matematica.promedio(suma, notas.size());
	}

	public abstract void mostrar();

	public boolean algunaNotaMenorA(double limite) {
		boolean encontrada = false;
		for (Double n : notas) {
			if (!encontrada && n < limite) {
				encontrada = true;
			}
		}
		return encontrada;
	}
}