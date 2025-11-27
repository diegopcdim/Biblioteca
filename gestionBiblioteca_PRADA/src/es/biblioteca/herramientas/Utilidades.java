package es.biblioteca.herramientas;

import java.time.LocalDate;

public class Utilidades {

//MÉTODOS
	public static int calcularEdadLibro(int anoPublicacion) {
		return LocalDate.now().getYear()-anoPublicacion;
	}
	public static boolean esTextoLargo(String texto) {
		return texto.length()>20;
	}
	public static boolean esNumeroPar(int numero) {
		return numero%2==0;
	}
	public static boolean estaEnRango(int valor, int min, int max) {
		return valor<=max && valor>=min;
	}
	public static String convertirMayusculas(String texto) {
		return texto.toUpperCase();
	}
}
