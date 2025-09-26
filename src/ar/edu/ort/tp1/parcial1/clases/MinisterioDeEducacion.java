package ar.edu.ort.tp1.parcial1.clases;

import java.util.ArrayList;

public class MinisterioDeEducacion {

	private ArrayList<Aula> aulas;

	public MinisterioDeEducacion() {

		this.aulas = new ArrayList<>();
	}

	public void informarAulaEnAlerta(String codigo) {
		boolean aulaEncontrada = false;
		for (int i = 0; i < aulas.size(); i++) {
			Aula aula = aulas.get(i);
			if (aula.igualCodigo(codigo)) {
				aulaEncontrada = true;
				aula.mostrar();
			} 
		}
		if (!aulaEncontrada) {
			System.out.println("No existe el aula: " + codigo);
		}
	}

	public double obtenerPorcAulasEnRiesgo() {

		int enAlerta = 0;

		for (Aula a : aulas) {
			if (a.estaEnAlerta()) {
				enAlerta++;
			}
		}

		return Matematica.porcentaje(enAlerta, aulas.size());
	}

	public void agregarAula(Aula aula) {
		this.aulas.add(aula);
	}

}