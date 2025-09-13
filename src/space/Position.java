package space;

import space.simulator.RandomGenerator;

/**
 * Rappresenta le coordinate di una posizione modellata come coppia di interi 
 * ascissa (x) ed ordinata (y), all'interno dell'{@link Space}.
 * <B>(DA COMPLETARE VEDI DOMANDA 1)</B>
 */
public class Position {
	
	public static Position random() {
		return RandomGenerator.randomPosition();
	}
	
	static public double distance(Position p0, Position p1) {
		final int dx = p1.getX()-p0.getX();
		final int dy = p1.getY()-p0.getY();
		return Math.sqrt(dx*dx+dy*dy); // Teorema di Pitagora
	}

	private int x;

	private int y;

	public Position(int x, int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return this.x;
	}

	public int getY() {
		return this.y;
	}

	/**
	 * Crea un oggetto {@link Position} traslato rispetto all'originale.
	 * @param r - rotazione associata alla direzioni verso cui spostarsi (delta su coordinate)
	 * @return il nuovo oggetto {@link Position} traslato 
	 */
	public Position trasla(Rotation r) {
		return new Position(getX()+r.getDx(), getY()+r.getDy());
	}

	@Override
	public String toString() {
		return "("+getX()+","+getY()+")";
	}

	@Override
	public int hashCode() {
		return this.x + this.y * space.costanti.SimulationConstants.DIMENSIONE;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return x == other.x && y == other.y;
	}
	
	

}
