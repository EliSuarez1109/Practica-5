package Practica5_Elizabeth_Miguel;

/**
 * @author Elizabeth Suarez - Miguel Gallego
 * Clase Tablero
 */

public class Tablero {

	private Personaje[][] personajes;
	public static final String RESET = "\u001B[0m";
	public static final String RED = "\u001B[31m";
	public static final String GREEN = "\u001B[32m";
	public static final String YELLOW = "\u001B[33m";
	public static final String BLUE = "\u001B[34m";
	public static final String PURPLE = "\u001B[35m";

	/**
	 * @author Miguel Gallego
	 * Crea el array de tablero
	 */
	public Tablero() {
		personajes = new Personaje[8][8];
	}
	
	/**
	 * @author Elizabeth Suarez
	 * Metodo para imprimir el tablero
	 */
	public void imprimirTablero() {
		System.out.println("\u001B[36m╔═══════════════════════════════════════════════════════════════════════════════════════════════╗\u001B[0m");
		System.out.printf("\u001B[36m║ \u001B[33m%-98s\u001B[36m\n", "                            »»» TABLERO MIGABETH CONQUEST «««");
		System.out.println("\u001B[36m╠═══════════════════════════════════════════════════════════════════════════════════════════════╣\u001B[0m");
		System.out.printf("\u001B[36m║ \u001B[37m%-98s\u001B[36m\n", "           0         1          2          3          4          5          6          7");
		System.out.println("\u001B[36m╠═══════════════════════════════════════════════════════════════════════════════════════════════╣\u001B[0m");

		for (int i = 0; i < 8; i++) {
			System.out.printf("\u001B[36m║ \u001B[37m%-5s\u001B[36m|", i);
			for (int j = 0; j < 8; j++) {
				if (personajes[i][j] != null) {
					String texto = (personajes[i][j].getSimbolo() + "(" + personajes[i][j].getVida() + ")");
					String color;

					switch (personajes[i][j].getColor()) {
					case "rojo":
						color = "\u001B[31m";
						break;
					case "verde":
						color = "\u001B[32m";
						break;
					case "amarillo":
						color = "\u001B[33m";
						break;
					case "azul":
						color = "\u001B[34m";
						break;
					case "morado":
						color = "\u001B[35m";
						break;
					default:
						color = "\u001B[0m";
					}

					String espacioIzq = " ".repeat((10 - texto.length()) / 2);
					String espacioDer = " ".repeat(10 - texto.length() - ((10 - texto.length()) / 2));
					System.out.printf("\u001B[36m%s\u001B[0m%s%s%s%s\u001B[36m|", espacioIzq, color, texto, "\u001B[0m", espacioDer);
				} else {
					System.out.printf("\u001B[36m%-10s\u001B[36m|", " ");
				}
			}
			System.out.println("\u001B[36m║\u001B[0m");
			//System.out.println();
			System.out.println("\u001B[36m╠═══════════════════════════════════════════════════════════════════════════════════════════════╣\u001B[0m");
		}
	}
	
	/**
	 * @author Miguel Gallego
	 * Coloca a los distintos en la posicion indicada y comprueba si es posible
	 * @param p Personaje 
	 * @param x Fila 
	 * @param y Columna
	 */
	public void colocarPersonaje(Personaje p, int x, int y) {
		if (personajes[x][y] == null) {
			personajes[x][y] = p;
		} else {
			System.out.println(
					"\u001B[31m╔══════════════════════════════╗\n" +
							"║ \u001B[37m¡POSICIÓN OCUPADA!      \u001B[31m║\n" +
							"╚══════════════════════════════╝" + RESET);
		}
	}
	
	/**
	 * @author Elizabeth Suarez
	 * Metodo para cambiar a los personajes de posicion en el tablero
	 * @param fila Fila del personaje
	 * @param columna Columna del personaje
	 * @param nuevaFila Fila objetivo
	 * @param nuevaColumna Columna objetivo
	 */
	public void moverPersonaje(int fila, int columna, int nuevaFila, int nuevaColumna) {

		Personaje personaje = personajes[fila][columna];

		personajes[nuevaFila][nuevaColumna] = personaje;
		personajes[fila][columna] = null;
		personaje.setPosicion(nuevaFila, nuevaColumna);
		if (personaje.getSimbolo() != 'H'){
			System.out.println(personaje.getNombre() + " se ha movido a (" + nuevaFila + "," + nuevaColumna + ") 🚶");
		}else{
			System.out.println(personaje.getNombre() + " se ha teleportado a (" + nuevaFila + "," + nuevaColumna + ") 🚶");
		}
	}
	
	/**
	 * @author Miguel Gallego
	 * Metodo para atacar 
	 * @param filaAtacante Fila ocupada por el atacante
	 * @param columnaAtacante Columna ocupada por el atacante
	 * @param filaEnemigo Fila ocupada por el enemigo objetivo
	 * @param columnaEnemigo Columna ocupada por el enemigo objetivo
	 * @throws InterruptedException Excepcion para detener el programa
	 */
	public void atacar( int filaAtacante, int columnaAtacante, int filaEnemigo, int columnaEnemigo) throws InterruptedException { 

		Personaje atacante = personajes[filaAtacante][columnaAtacante];
		Personaje enemigo = personajes[filaEnemigo][columnaEnemigo];


		int danio = atacante.atacar(enemigo);
		int ataque = aplicarBonificaciones(atacante, enemigo, danio); 

		if (enemigo.getSimbolo()!= 'H'){
			enemigo.recibirDanio(ataque);
			System.out.println(atacante.getNombre() + " (" + atacante.getSimbolo() + ") ataca a " +
					enemigo.getNombre() + " (" + enemigo.getSimbolo() + ") causando " + ataque + " de daño ⚔");
			Thread.sleep(4000);
		}else{
			System.out.println("El hechicero ha recibido "+ ataque + " de daño \u001B[31m💔\u001B[0m");
			Thread.sleep(4000);
			System.out.println("Pero ... se rehuso a morir \u001B[31m❤\u001B[0m ");
		}



		if (!enemigo.estaVivo()) {
			System.out.println(enemigo.getNombre() + " ha sido eliminado ☠");
			personajes[filaEnemigo][columnaEnemigo] = null;
		}

	}
	
	/**
	 * @author Elizabeth Suarez
	 * Aplica las bonificaciones de ataque segun el personaje atacante y el objetivo
	 * @param atacante Personaje atacante
	 * @param enemigo Personaje enemigo
	 * @param ataqueBase Daño base sin bonificacion
	 * @return Daño con la bonificacion aplicada
	 */
	private int aplicarBonificaciones(Personaje atacante, Personaje enemigo, int ataqueBase) {
		if (atacante instanceof Arquero && enemigo instanceof Lancero) {
			return ataqueBase * 3;
		}
		if (atacante instanceof Soldado && enemigo instanceof Arquero) {
			return ataqueBase * 2;
		}
		if (atacante instanceof Caballero && (enemigo instanceof Arquero || enemigo instanceof Soldado)) {
			return ataqueBase * 2;
		}
		if (atacante instanceof Lancero && enemigo instanceof Caballero) {
			return ataqueBase * 5;
		}
		return ataqueBase;
	}
	
	/**
	 * @author Elizabeth Suarez
	 * Comrueba si la posicion esta ocupada
	 * @param fila fila
	 * @param columna  columna
	 * @return True/False
	 */
	public boolean ocupado(int fila, int columna) {
		return personajes[fila][columna] != null;
	}
	
	/**
	 * @author Miguel Gallego
	 * Reinica el tablero una vez concluida la primera ejecucion
	 */
	public void eliminartablero() {
		personajes = new Personaje[8][8];
	}

	
	// Get-Set
	/**
	 * @author Miguel Gallego
	 * Método Get. Obtener personajes
	 * @return Array de personajes (Tablero)
	 */
	public Personaje[][] getPersonajes() {
		return personajes;
	}
	
	/**
	 * @author Elizabeth Suarez
	 * Método set de Personajes. Modifficar personajes
	 * @param personajes
	 */
	public void setPersonajes(Personaje[][] personajes) {
		this.personajes = personajes;
	}

}

