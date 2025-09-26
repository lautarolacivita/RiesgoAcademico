package ar.edu.ort.tp1.parcial1.clases;

import java.util.ArrayList;

public class AulaPracticaIntensiva extends Aula {

	private Dificultad dificultad;
	private int ejerciciosEntregados;

	public AulaPracticaIntensiva(String codigo, int cantidadInscriptos, ArrayList<Double> notas,
			int ejerciciosEntregados, Dificultad dificultad) {
		super(codigo, cantidadInscriptos, notas);
		this.ejerciciosEntregados = ejerciciosEntregados;
		this.dificultad = dificultad;
	}

	@Override
	boolean estaEnAlerta() {
		boolean alerta = false; 
		if (ejerciciosEntregados <= 50 && promedioNotas() <= 6){
			alerta = true; 
		}
        boolean alertaExtra = (dificultad == Dificultad.BAJO && algunaNotaMenorA(4));
        return alerta || alertaExtra;
    }

	@Override
	public void mostrar() {

		System.out.println("Dificultad: " + dificultad);

	}

}
