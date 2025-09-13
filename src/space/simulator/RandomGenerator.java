package space.simulator;

import static space.costanti.SimulationConstants.DIMENSIONE;

import java.util.*;

import space.Position;

public class RandomGenerator {

	static final public Random random = new Random();
	
	/**
	 * @return le coordinate di una posizione scelta a caso tra quelle
	 *         all'interno dell'ambiente di simulazione
	 */
	static public Position randomPosition() {
		final int x = 1 + random.nextInt(DIMENSIONE-2);
		final int y = 1 + random.nextInt(DIMENSIONE-2);
		return new Position(x,y);
	}

	/**
	 * Metodo di utilita' per decidere se si verifica o meno un evento di probabilita' data
	 * secondo una distribuzione uniforme
	 * @param p - la probabilita' dell'evento che si deve verificare o meno
	 * @return true se e solo se l'evento di data probabilita' si e' verificato
	 */
	static public boolean onEventWithProbability(double p) {
		if (p<0 || p>1)
			throw new IllegalArgumentException("Atteso un valore p tale che 0<=p<=1");
		return ( random.nextDouble() < p );
	}

	static public <T> T randomlyChoose(Collection<T> collection) {
		if (collection.isEmpty())
			throw new NoSuchElementException("Non posso scegliere a caso un elemento da una collezione vuota!");
		final ArrayList<T> arrayList = new ArrayList<T>(collection);
		return arrayList.get(random.nextInt(collection.size()));
	}
	
}
