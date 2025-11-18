package Practica5_Elizabeth_Miguel;


public class Arquero extends Personaje {
	
	/**
	 * @author Elizabeth Suarez
	 * Constructor de Arquero
	 * @param x Fila inicial
	 * @param y Columna inicial
	 * @param color Color del personaje
	 */
	public Arquero(int x, int y, String color) {
		super("Arquero",10, 10, 4, 3, 2, 15, 'A', x, y, color);
	}
	
	/**
	 * @author Miguel Gallego
	 */
	public Arquero() {
		super("Arquero",10, 10, 4, 3, 2, 15);
	}

	/**
	 * @author Miguel Gallego
	 * Metodo sobreescrito de atacar
	 */
	@Override
	public int atacar(Personaje enemigo) {
		int ataque = (int) (Math.random() * ataqueMax);
		int defensa = (int) (Math.random() * enemigo.defensaMax);
		int danio = Math.max(0, ataque - defensa);
		return danio;
	}

	/**
	 * @author Elizabeth Suarez
	 * Metodo sobrescrito para mostrar Informacion
	 */
	@Override
	public void info () {
		super.info();
		System.out.println("\033[3m		\"Mis flechas no conocen piedad, solo su blanco\"\033[0m");

	}

}
