package Practica5_Elizabeth_Miguel;

public class Hechicero extends Personaje {

	/**
	 * @author Elizabeth Suarez
	 * Constructor de Hechicero
	 * @param x Fila inicial
	 * @param y Columna inicial
	 * @param color Color del personaje
	 */
	public Hechicero( int x, int y, String color) {
		super("Hechicero",1, 1, 1, 20, 20, 0, 'H', x, y, color);

	}
	
	/**
	 * @author Miguel Gallego
	 */
	public Hechicero(){
		super("Hechicero",1, 1, 1, 20, 20, 0);
	}

	/**
	 * @author Miguel Gallego
	 * Metodo sobreescrito de atacar
	 */
	@Override
	public int atacar(Personaje enemigo) {
		return 0;
	}

	/**
	 * @author Elizabeth Suarez
	 * Metodo sobrescrito para mostrar Informacion
	 */
	@Override
	public void info () {
		System.out.println("   \u001B[1m?????????\u001B[0m");
		System.out.println("	Coste ₲: ????" );
		System.out.println("	Vida ❤: ????" );
		System.out.println("	Ataque ⚔: ????" );
		System.out.println("	Defensa 🛡️: ????" );
		System.out.println("	Rango ataque ⏩: ????" );
		System.out.println("	Rango Movimiento 🚶: ????" );
		System.out.println("	\033[3m\"El personaje mas debil de todos, solo puede recibir 1 de daño\"\033[0m");

	}

}
