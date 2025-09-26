package ar.edu.ort.tp1.parcial1.clases;

import java.util.ArrayList;

public class AulaPractica extends Aula {
	
	private int ejerciciosEntregados;
	
	public AulaPractica(String codigo, int cantidadInscriptos, ArrayList<Double> notas, int ejerciciosEntregados) {
        super(codigo, cantidadInscriptos, notas);
        this.ejerciciosEntregados = ejerciciosEntregados;
    }
	
	@Override
	boolean estaEnAlerta() {
		 return ejerciciosEntregados <= 50 && promedioNotas() <= 6;
	}

	@Override
	public void mostrar() {
		System.out.println("Ejercicios entregados: " + ejerciciosEntregados);

	}
}
