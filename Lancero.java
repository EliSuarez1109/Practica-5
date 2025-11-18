package Practica5_Elizabeth_Miguel;

public class Lancero extends Personaje {

	/**
	 * @author Elizabeth Suarez
	 * Constructor de Lancero
	 * @param x Fila inicial
	 * @param y Columna inicial
	 * @param color Color del personaje
	 */
	public Lancero(int x, int y, String color) {
		super("Lancero",10, 10, 4, 2, 2, 5, 'L', x, y, color);
	}
	
	/**
	 * @author Miguel Gallego
	 */
	public Lancero() {
		super("Lancero",10, 10, 4, 2, 2, 5);
	}

	/**
	 * @author Miguel Gallego
	 * Metodo sobreescrito de atacar
	 */
	@Override
	public int atacar(Personaje enemigo) {
		int ataque = (int) (Math.random() * ataqueMax);
		int defensa = (int) (Math.random() * enemigo.defensaMax);  
		return Math.max(0, ataque - defensa);
	}

	/**
	 * @author Elizabeth Suarez
	 * Metodo sobrescrito para mostrar Informacion
	 */
	@Override
	public void info () {
		super.info();
		System.out.println("\033[3m		\"Mi lanza es rápida, mi enemigo es lento\"\033[0m");

	}

}
