package Practica5_Elizabeth_Miguel;


public class Soldado extends Personaje {

	/**
	 * @author Elizabeth Suarez
	 * Constructor de Soldado
	 * @param x Fila inicial
	 * @param y Columna inicial
	 * @param color Color del personaje
	 */
	public Soldado(int x, int y, String color) {
		super("Soldado", 10, 10, 7, 1, 1, 10, 'S', x, y, color);
	}

	/**
	 * @author Miguel Gallego
	 */
	public Soldado() {
		super("Soldado", 10, 10, 7, 1, 1, 10);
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
		System.out.println("\033[3m 	\"Un ejército es tan fuerte como la voluntad de sus soldados\"\033[0m");
	}

}
