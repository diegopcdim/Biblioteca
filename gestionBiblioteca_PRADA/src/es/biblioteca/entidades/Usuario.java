package es.biblioteca.entidades;

public class Usuario {
//2.1 ATRIBUTOS
	private static final int MAX_LIBROS_PRESTADOS = 3;
	private String nombre;
	private String tipoUsuario;
	private int librosPrestados;

	
	//2.2 CONSRUCTORES
	public Usuario() {
		this.nombre = "nada";
		this.tipoUsuario = "nada";
		this.librosPrestados = 0;
	}
	public Usuario(String nombre, String tipoUsuario, int librosPrestados) {
		this.nombre = nombre;
		this.tipoUsuario =tipoUsuario;
		this.librosPrestados = librosPrestados;
	}
	
	//GETTERS Y SETTERS
	public void setnombre(String nombre) {
		this.nombre = nombre;
	}
	public String getnombre() {
		return nombre;
	}
	
	public void settipoUsuario(String tipoUString) {
		this.tipoUsuario = tipoUString;
	}
	public String gettipoUsuario() {
		return tipoUsuario;
	}
	
	public void setlibrosPrestados(int librosPrestados) {
		if (librosPrestados<0) {
			System.out.println("ERROR: El número de libros prestados no puede ser negativo");
		} else {
			this.librosPrestados = librosPrestados;
		}
		
	}
	public int getlibrosPrestados() {
		return librosPrestados;
	}
	
	//MÉTODOS
	public String resumenUsuario() {
		return this.nombre+" - "+this.tipoUsuario;
	}
	public boolean puedePedirPrestamo() {
		return this.librosPrestados<MAX_LIBROS_PRESTADOS;
	}
	public void registrarPrestamo() {
		if (puedePedirPrestamo() == true) {
			setlibrosPrestados(++librosPrestados);
		}
	}
	public boolean nombreContiene(String texto) {
		return this.nombre.contains(texto);
	}
	public String toString() {
		return "Nombre: "+this.nombre+"\nTipo de usuarios: "+this.tipoUsuario+"|nCantidad de libros prestados:"+this.librosPrestados;
	}
}
