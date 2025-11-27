package es.biblioteca;

import es.biblioteca.entidades.Libro;
import es.biblioteca.entidades.Usuario;
import es.biblioteca.herramientas.Utilidades;

public class Main {

	public static void main(String[] args) {
		System.out.println("---INICIANDO PROGRAMAAAA---");
		
		Libro L1 = new Libro("La sombra del Viento", "Carlos Ruiz Zafón", 2005, 130000);
		System.out.println(L1.tostrString());
		System.out.println("Es best seller: " + L1.esBestSeller());
		System.out.println("Es "+L1.compararAno(2009)+" que el año introducido");
		L1.setAutor("Quevedo el cantante");
		System.out.println(L1.tostrString());
		
		Usuario U1 = new Usuario("José", "Estudainte", 2);
		System.out.println("\n"+U1.resumenUsuario());
		System.out.println("Puede pedir préstamo: "+ U1.puedePedirPrestamo());
		U1.registrarPrestamo();
		System.out.println("Puede pedir préstamo: "+ U1.puedePedirPrestamo());
		
		System.out.println(Utilidades.calcularEdadLibro(L1.getanoPublicacion())) ;
		
		System.out.println(Utilidades.convertirMayusculas(L1.getTitulo()));
		System.out.println(Utilidades.esTextoLargo(L1.getTitulo()));
		System.out.println("El nombre " + U1.getnombre() + " contiene el texto introducido \"os\": " + U1.nombreContiene("os"));
		System.out.println("---FINALIZANDO PROGRAMAAAA---");
	}

}
