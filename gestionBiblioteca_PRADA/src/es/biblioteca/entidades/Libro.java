package es.biblioteca.entidades;

import java.time.*;

public class Libro {
//1.1 ATRIBUTOS
	//Constntes
	public static final boolean  DISPONIBLE = true;
	private static final int ANO_ANTIGUO = 2000;
	private static final int CANTIDAD_BEST_SELLER = 100000;
	//Variables
	public String titulo;
	private String autor;
	private int anoPublicacion;
	private int copiasVendidas;

	
	// 1.2 COSNTRUCTORES
	
	//Constructor vacío
	public Libro() {
		this.titulo = "nada";
		this.autor = "nada";
		this. anoPublicacion = 0;
		this.copiasVendidas = 0;
	}
	
	//Constructor con solo título
		public Libro (String titulo) {
			this.titulo = titulo;
			this.autor = "nada";
			this. anoPublicacion = 0;
			this.copiasVendidas = 0;
		}
		
	//Constructor con parámetros
	
	public Libro(String titulo, String autor, int anoPublicacion, int copiasVendidas) {
		this.titulo = titulo;
		this.autor = autor;
		this. anoPublicacion = anoPublicacion;
		this.copiasVendidas = copiasVendidas;
	}
	
	
	// GETTERS Y SETTERS
		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}
		public String getTitulo() {
			return titulo;
		}
		
		public void setAutor(String autor) {
			this.autor = autor;
		}
		public String getAutor() {
			return autor;
		}
			
		public void setanoPublicacion(int anoPublicacion) {
			if (anoPublicacion<=LocalDate.now().getYear()) {
				this.anoPublicacion = anoPublicacion;	
			} else {
				System.out.println("ERROR: El año de publiación no puede ser posterior al año actual.");
			}
			
		}
		public int getanoPublicacion() {
			return anoPublicacion;
		}
		
		public void setcopiasVendidas(int copiasVendidas) {
			this.copiasVendidas = copiasVendidas;
		}
		public int getcopiasVendidas() {
			return copiasVendidas;
		}
		
	//1.3 MÉTODOS
	
	//Método mostrar información
	public void mostrarInformacion() {
		System.out.println("Título: "+this.titulo+"\nAutor: "+this.autor+"\nAño: "+this.anoPublicacion);
	}
	
	//Método es antiguo
	public boolean esAntiguo() {
		return this.anoPublicacion<ANO_ANTIGUO;
	}
	
	//Método Actualizador
	public void actualizarAutor(String nuevoNombre) {
		if (nuevoNombre != null) {
			setAutor(nuevoNombre);
		} else {
			System.out.println("ERROR, introduzca un nombre de autor: ");
		}
	}
	//Método Best Seller
	public boolean esBestSeller() {
		return copiasVendidas > CANTIDAD_BEST_SELLER;
	}
	//Método compararAno
	public String compararAno(int nuevoAno) {
		if (nuevoAno>this.anoPublicacion) {
			return "Más antiguo";
		} else {
			if (nuevoAno<getanoPublicacion()) {
				return "Más reciente";
			} else {
				return "Igual";
			}
		}
	}
	//método tostring
	public String tostrString() {
		return "Título: "+this.titulo+"\nAutor: "+this.autor+"\nAño de publicación: "+this.anoPublicacion+"\nCopias vendidas: "+this.copiasVendidas;
	}
	
}
