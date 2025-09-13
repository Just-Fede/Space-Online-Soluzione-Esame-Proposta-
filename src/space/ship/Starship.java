package space.ship;

import static space.costanti.SimulationConstants.*;
import static space.simulator.RandomGenerator.onEventWithProbability;

import java.awt.Image;
import java.util.Set;

import space.Space;
import space.Position;
import space.Rotation;
import space.Station;
import space.ship.TeamFactory.Team;
import space.Bomb;

public abstract class Starship 
{

	private Space space;

	private Position position;  // position corrente

	private Rotation rotation;  // rotation corrente

	private Bomb load; /* load = caric esplosivo: colpo disponibile */

	private Station station;

	private int id;

	public Starship(Space space) {
		this.id = TeamFactory.getTeam(this.getClass()).nextProg();
		this.space = space;
		this.station = space.getStationByType(this.getClass());
		this.position = space.randomPosition();
		/* n.b. si parte con una rotation casuale */
		this.rotation = Rotation.random();
		this.load = null;
	}
	
	public boolean nellaStazione() {
		return getPosition().equals(this.getStation().getPosition());
	}
	
	public Bomb load() {
		final Bomb daScaricare = this.load;
		this.load = null;
		return daScaricare;
	}

	public boolean isArmato() {
		return ( this.getLoad()!=null );
	}

	public Bomb getLoad() {
		return this.load;
	}

	public void setLoad(Bomb bomb) {
		this.load = bomb;
	}

	public Position getPosition() {
		return this.position;
	}

	public void setPosition(Position nuova) {
		this.position = nuova;
	}

	public Team getTeam() {
		return TeamFactory.getTeam(this.getClass());
	}
	
	public Station getStation() {
		return this.station;
	}

	public void setRotation(Rotation dir) {
		this.rotation = dir;
	}
	
	public Rotation getRotation() {
		return this.rotation;
	}

	public Space getSpace() {
		return this.space;
	}
	
	public boolean shoot(int step) 
	{
		 // DA CAMBIARE VEDI DOMANDA 4a
		
		for(Starship s : this.space.getStarship())
		{
			if(s.getTeam() == this.getTeam())
				continue;
			
			if(this.getRotation().getDx() == 1 && s.getPosition().getX() > this.getPosition().getX() && s.getPosition().getY() == this.getPosition().getY())
				return true;
			
			if(this.getRotation().getDx() == -1 && s.getPosition().getX() < this.getPosition().getX() && s.getPosition().getY() == this.getPosition().getY())
				return true;
			
			if(this.getRotation().getDy() == 1 && s.getPosition().getY() > this.getPosition().getY() && s.getPosition().getX() == this.getPosition().getX())
				return true;
			
			if(this.getRotation().getDy() == -1 && s.getPosition().getY() < this.getPosition().getY() && s.getPosition().getX() == this.getPosition().getX())
				return true;
		}
		
		return false;
	}

	public boolean rotate(int step) {
		 // DA CAMBIARE VEDI DOMANDA 2b & 2d
		return ( onEventWithProbability(PROBABILITA_CAMBIO_ROTAZIONE) ) ;
	}

	public Rotation rotate(Set<Rotation> possible) {
		 // DA CAMBIARE VEDI DOMANDA 2b & 2d
		return Rotation.random(possible);
	}
	
	public Image getImage() {
		final Team team = getTeam();
        return team.getShipImage();
	}

	@Override
	public String toString() {
		return Starship.class.getSimpleName()+" "+getId();
	}

	public int getId() {
		return this.id;
	}

}
