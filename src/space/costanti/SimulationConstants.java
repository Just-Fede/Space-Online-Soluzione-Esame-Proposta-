package space.costanti;

import space.Bomb;

public class SimulationConstants {

	/**
	 * La {@link Space} e' un quadrato di queste dimensioni (incluso i bordi)
	 */
	static final public int DIMENSIONE = 30;

	/**
	 * Numero per ogni tipologia
	 */
	static final public int NUMERO_PER_TIPOLOGIA = 3;

	/**
	 * Durata (in passi) totale della simulazione
	 */
	static final public int DURATA_SIMULAZIONE = 1000;

	/**
	 * Pausa (in millisecondi) tra due passi consecutivi della simulazione
	 */
	static final public int RITMO = 100; // millisecondi
	
	/**
	 * Probabilita' di un cambio di rotazione di una {@link Starship}
	 */
	static final public double PROBABILITA_CAMBIO_ROTAZIONE = 0.05d;

	/**
	 * Probabilita' di sparare una {@link Bomb} da parte di un {@link Starship}
	 */
	static final public double PROBABILITA_SPARO = 0.1d;
	
	/**
	 * Percentuale di ostacoli nello {@link Space}
	 */
	static final public double PERCENTUALE_OSTACOLI = 0.04d;

	/**
	 * Lunghezza degli ostacoli nello {@link Space}
	 */
	static final public double LUNGHEZZA_OSTACOLI = 4;

	/**
	 * Incremento traccia (per la luminosita' del colore)
	 */
	static final public int DELTA_TRACE = 50;
	
	/**
	 * Durata (in passi) dell'animazione di una esplosione
	 */
	static final public int	DURATA_DELL_ESPLOSIONE = 3; // in passi

}
