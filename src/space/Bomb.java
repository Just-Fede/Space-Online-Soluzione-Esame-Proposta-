package space;

import space.ship.Starship;

public class Bomb {

	private Position position;
	
	private Starship shooter;
	
	private Starship hit;
	
	private Rotation direction;
	
	public Bomb(Starship shooter) {
		this.position = shooter.getPosition();
		this.direction = shooter.getRotation();
		this.shooter = shooter;
		this.hit = null;
	}

	public void setPosition(Position position) {
		this.position = position;
	}

	public Position getPosition() {
		return this.position;
	}
	
	public Rotation getDirection() {
		return this.direction;
	}
	
	public void setDirection(Rotation dir) {
		this.direction = dir;
	}

	/**
	 * 
	 * @return il lanciatore di questo colpo
	 */
	public Starship getShooter() {
		return this.shooter;
	}

	/**
	 * 
	 * @return chi e' stato colpito da questo colpo (<tt>null</tt> altrimenti)
	 */
	public Starship getHit() {
		return this.hit;
	}

	public void setHit(Starship colpito) {
		this.hit = colpito;
	}

}
