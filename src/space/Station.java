package space;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import space.ship.Starship;

public class Station {

	private Position position;

	private Set<Bomb> bombs; // bombe fornite alla propria squadra sinora

	private Class<? extends Starship> type;

	public Station(Position pos, Class<? extends Starship> type) {
		this.position  = pos;
		this.bombs = new HashSet<>();
		this.type = type;
	}

	public Class<? extends Starship> getType() {
		return this.type;
	}
	
	public Position getPosition() {
		return this.position;
	}
	
	public void supplyBomb(Starship ship) {
		final Bomb bomb = new Bomb(ship);
		this.bombs.add(bomb);
		ship.setLoad(bomb);
	}

	public Set<Bomb> getBombs() {
		return Collections.unmodifiableSet(this.bombs);
	}
	
}
