package Practica5_Elizabeth_Miguel;

/**
 * @author Elizabeth Suarez - Miguel Gallego
 * Clase Jugador
 */
public class Jugador {
	private String nombre;
	private String color;
	private Personaje[] ejercito;
	private int cantidadPersonajes;

	/**
	 * @author Miguel Gallego
	 * Constructor de Jugador 
	 * @param nombre Nombre 
	 * @param color Color seleccionado
	 */
	public Jugador(String nombre, String color) { 
		this.nombre = nombre;
		this.color = color;
		this.ejercito = new Personaje[11]; 
		this.cantidadPersonajes = 0;
	}

	/**
	 * @author Elizabeth Suarez
	 * Añade personajes al array personal de cada jugador y comprueba si supero la cantidad maxima
	 * @param p Personaje a añadir
	 */
	public void agregarPersonaje(Personaje p) {
		if (cantidadPersonajes < ejercito.length) {
			ejercito[cantidadPersonajes] = p;
			cantidadPersonajes++;
		} else {
			System.out.println("No se pueden agregar más personajes al ejército.");
		}
	}

	/**
	 * @author Miguel Gallego
	 * Comprueba si el ejercito aun tiene personajes y no ha sido eliminado
	 * @return True/False
	 */
	public boolean ejercitoEliminado() {
		for (int i = 0; i < cantidadPersonajes; i++) {
			if (ejercito[i].estaVivo()) {
				return false;
			}
		}
		return true;
	}

	/**
	 * @author Elizabeth Suarez
	 * Funcion para curar Al ejercito
	 */
	public void curarEjercito() {
		for (int i = 0; i < cantidadPersonajes; i++) {
			if (ejercito[i] != null && ejercito[i].estaVivo()) {
				System.out.println(ejercito[i].getNombre() + ": ");
				ejercito[i].curar();
			}
		}

	}

	/**
	 * @author Miguel Gallego
	 * Comprueba si un personaje pertenece al jugador que esta de turno a patir del color
	 * @param fila  fila del personaje a comprobar
	 * @param columna columna del personaje a comprobar
	 * @param p  Copia del tablero 
	 * @return true/False
	 */
	public boolean ejercitoMio (int fila ,int columna, Personaje[][] p) {

		if (p[fila][columna]== null) {
			return false;
		}

		return p[fila][columna].getColor().equals(this.color);
	}
	
	/**
	 * @author Elizabeth Suarez
	 * Elimina el array de ejercito
	 */
	public void eliminarEjercito() {
		for (int i = 0; i < cantidadPersonajes; i++) {
			ejercito[i] = null; 
		}
		cantidadPersonajes = 0;
	}


	// Get-Set
	/**
	 * @author Elizabeth Suarez - Miguel Gallego
	 * Metodos Get -Set
	 * 
	 */
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getCantidadPersonajes() {
		return cantidadPersonajes;
	}

}

