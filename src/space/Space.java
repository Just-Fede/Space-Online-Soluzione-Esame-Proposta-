package space;

import static space.costanti.SimulationConstants.DELTA_TRACE;
import static space.costanti.SimulationConstants.DIMENSIONE;
import static space.costanti.SimulationConstants.DURATA_DELL_ESPLOSIONE;
import static space.costanti.SimulationConstants.LUNGHEZZA_OSTACOLI;
import static space.costanti.SimulationConstants.PERCENTUALE_OSTACOLI;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import space.ship.TeamFactory;
import space.simulator.RandomGenerator;
import space.ship.Starship;


/**
 * 
 */
public class Space {

	public static Space creaSpaceWithoutBorders(int dim) {
		final Space onlyBorders = new Space(dim);
		onlyBorders.obstacles.clear();
		onlyBorders.stations.clear();
		return onlyBorders;
	}

	final private List<Starship> ship;

	final private Map<Class<? extends Starship>,Station> stations;

	final private Set<Bomb> bombs; // gia' lanciate

	final private Map<Position, Integer> pos2trace;      // pos. traccia
	final private Map<Position, Color> pos2color;        // pos. color
	final private Map<Position, Integer> pos2explosion;  // pos. esplosione in corso
	
	final private Set<Position> obstacles;

	final private int dimension;

	/**
	 * Crea con le dimensioni di default
	 */
	public Space() {
		this(DIMENSIONE);
	}

	/**
	 * Crea un (quadrato) delle dimensioni date.
	 * @param dim - dimension
	 */
	public Space(int dim) {
		this.ship = new ArrayList<>();
		this.bombs = new HashSet<>();
		this.pos2trace = new HashMap<>();
		this.pos2color = new HashMap<>();
		this.pos2explosion = new HashMap<>();
		this.obstacles = new HashSet<>();
		this.stations = new HashMap<>();
		this.initBorders(dim);
		this.initObstacles(dim);
		this.initStations();
		this.dimension = dim;
	}
	
	private void initBorders(int dim) {
		for(int i=0; i<dim; i++) {
			addObstacle(new Position(0, i));
			addObstacle(new Position(i, 0));
			addObstacle(new Position(dim-1, i));
			addObstacle(new Position(i, dim-1));
		}
	}
	

	public int getDimension() {
		return this.dimension;
	}

	public List<Starship> getStarship() {
		return this.ship;
	}
	
	public Position randomPosition() {
		Position c = null;
		do {
			c = RandomGenerator.randomPosition();
		} while (onObstacle(c));
		return c;
	}


	private void initObstacles(int dim) 
	{
		final double n = (dim*(dim-4)+4)*PERCENTUALE_OSTACOLI/LUNGHEZZA_OSTACOLI;
		for(int i=0; i<Math.round(n); i++) {			
			Position pos = randomPosition();
			for(int c=0; c<LUNGHEZZA_OSTACOLI; c++) {
				addObstacle(pos);
			    pos = pos.trasla(Rotation.random());
			}
		}
	}
	
	public boolean addObstacle(Position c) {
		for(Station station : this.getStations())
			if (c.equals(station.getPosition()))
				return false;
		this.obstacles.add(c);
		return true;
	}

	public Set<Position> getObstacles() {
		return this.obstacles;
	}
	
	private void initStations() {
		for(Class<? extends Starship> type : TeamFactory.getSingleton().getAllTeams()) {
			final Position free = randomPosition();
			final Station station = new Station(free, type);
			this.stations.put(type, station);
		}
	}

	public Station getStationByType(Class<? extends Starship> type) {
		return Objects.requireNonNull(this.stations.get(type), "Tipo "+type+" ignoto!");
	}

	public Collection<Station> getStations() {
		return this.stations.values();
	}

	public boolean onObstacle(Position pos) {
		return this.getObstacles().contains(pos);
	}

	public void add(Bomb bomba) {
		this.bombs.add(bomba);
	}

	public Collection<Bomb> getBombs() {
		return this.bombs;
	}

	public boolean remove(Bomb p) {
		return this.bombs.remove(p);
	}

	public Map<Position, Integer> getTrace() {
		return this.pos2trace;
	}

	public Integer getTrace(Position p) {
		return this.pos2trace.get(p);
	}

	public Color getTraceColor(Position p) {
		return this.pos2color.get(p);
	}

	public int getTraceTowards(Position reference, Rotation rotation) {
		final Position adiacente = reference.trasla(rotation);
		final Integer trace = getTrace(adiacente);
		if (trace!=null) {
			return trace;
		} 
		return 0;
	}	

	public void leaveTrace(Color color, Position p) {
		if (onObstacle(p)) 
			throw new IllegalArgumentException("Non si puo' attraversare un ostacolo!");
		Integer level = this.pos2trace.get(p);
		if (level==null) level = Integer.valueOf(0);
		level = level + DELTA_TRACE;
		this.pos2trace.put(p, level);
		this.pos2color.put(p, color);
	}

	public void traceDissipation() {
		final Set<Position> tobeRemoved = new HashSet<>();
		for(Position c : this.pos2trace.keySet()) {
			int oldLevel = this.pos2trace.get(c);
			final int newLevel = oldLevel-1;
			if (newLevel<=0)
				tobeRemoved.add(c);
			else
				this.pos2trace.put(c, newLevel);
		}
		this.pos2trace.keySet().removeAll(tobeRemoved); // trace level
		this.pos2color.keySet().removeAll(tobeRemoved); // trace color
	}

	/**
	 * Restituisce l'insieme degli oggetti {@link Rotation} che possono
	 * essere adottate a partire dalla posizione passata come riferimento,
	 * oppure l'insieme vuoto se nessuna e' possibile.<BR/>
	 * @param reference - la posizione di partenza
	 * @return l'insieme delle rotazioni corrispondenti a direzioni lecite 
	 *         (ovvero senza che si finisce per urtare degli obstacles)
	 */
	public Set<Rotation> getPossibleRotations(Position reference) {
		/* seleziona direzioni verso posizioni adiacenti 
		 * al riferimento ma che non siano sul bordo */		
		final Set<Rotation> possible = new HashSet<>();
		possible.addAll(Rotation.ALL_CLOCKWISE);
		final Iterator<Rotation> it = possible.iterator();
		while (it.hasNext()) {
			final Position dest = reference.trasla(it.next());
			if (this.onObstacle(dest))
				it.remove();
		}
		return possible;
	}

	
	public void boom(Position pos) {
		this.pos2explosion.put(pos, Integer.valueOf(1));
	}
	
	public Map<Position, Integer> getExplosions() {
		return this.pos2explosion;
	}

	public Integer getExplosionLevel(Position pos) {
		return this.pos2explosion.get(pos);
	}

	public Integer incExplosionLevel(Position pos) {
		final Integer oldValue = this.getExplosionLevel(pos);
		final Integer newValue = this.pos2explosion.put(pos, oldValue+1);
		if (newValue>DURATA_DELL_ESPLOSIONE)
			this.pos2explosion.remove(pos);
		return newValue;
	}
}
