package ar.edu.ort.tp1.parcial1;

import java.util.ArrayList;
import java.util.Arrays;

import ar.edu.ort.tp1.parcial1.clases.AulaPractica;
import ar.edu.ort.tp1.parcial1.clases.AulaPracticaIntensiva;
import ar.edu.ort.tp1.parcial1.clases.AulaTeoria;
import ar.edu.ort.tp1.parcial1.clases.Dificultad;
import ar.edu.ort.tp1.parcial1.clases.MinisterioDeEducacion;

public class Test {

	public static void main(String[] args) {
		MinisterioDeEducacion ministerio = new MinisterioDeEducacion();

		agregarAulasDePrueba(ministerio);
		testearPorcentajeDeAulasEnAlerta(ministerio);
		System.out.println("------------------");
		testearInformarAlerta(ministerio);
	}

	private static void agregarAulasDePrueba(MinisterioDeEducacion ministerio) {
		ArrayList<Double> notas1 = new ArrayList<>(Arrays.asList(10.0, 7.0, 4.0, 5.0, 9.0, 2.0, 6.0));
		ArrayList<Double> notas2 = new ArrayList<>(Arrays.asList(7.0, 10.0, 6.0, 2.0, 2.0, 5.0));
		ArrayList<Double> notas3 = new ArrayList<>(Arrays.asList(7.0, 10.0, 6.0, 2.0, 2.0, 5.0,7.0, 4.0, 6.0, 2.0, 2.0, 5.0));
		ArrayList<Double> notas4 = new ArrayList<>(Arrays.asList(.0, 10.0, 6.0, 2.0,.0, 10.0, 6.0, 2.0));
		ArrayList<Double> notas5 = new ArrayList<>(Arrays.asList(2.0, 4.0, 2.0, 4.0, 5.0, 6.0, 2.0, 10.0, 10.0));
		ArrayList<Double> notas6 = new ArrayList<>(Arrays.asList(10.0, 4.0, 5.0, 2.0, 7.0, 10.0, 9.0));
	
		ministerio.agregarAula(new AulaTeoria("Aula01", notas1.size() , notas1, 18));
		ministerio.agregarAula(new AulaPractica("Aula02", notas2.size(), notas2, 55));
		ministerio.agregarAula(new AulaPractica("Aula03", notas3.size(), notas3 , 25));
		ministerio.agregarAula(new AulaTeoria("Aula04", notas4.size(), notas4 , 30));
		ministerio.agregarAula(new AulaPracticaIntensiva("Aula05", notas5.size(), notas5, 110, Dificultad.BAJO));
		ministerio.agregarAula(new AulaPracticaIntensiva("Aula06", notas6.size(), notas6 , 115, Dificultad.MEDIO));

	}

	private static void testearPorcentajeDeAulasEnAlerta(MinisterioDeEducacion ministerio) {
		double porcentaje = ministerio.obtenerPorcAulasEnRiesgo();
		System.out.println("Porcentaje de aulas en alerta academica es: " + porcentaje + "%");
	}

	private static void testearInformarAlerta(MinisterioDeEducacion ministerio) {
		// No hay nada que hacer aquí...
		ministerio.informarAulaEnAlerta("Aula01");
		ministerio.informarAulaEnAlerta("Aula02");
		ministerio.informarAulaEnAlerta("Aula03");
		ministerio.informarAulaEnAlerta("Aula04");
		ministerio.informarAulaEnAlerta("Aula05");
		ministerio.informarAulaEnAlerta("Aula06");
		ministerio.informarAulaEnAlerta("Aula99");
	}

}