package space;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import space.simulator.RandomGenerator;

/**
 * Questa classe modella una direzione (incrementale) sul 
 * piano cartesiano come coppia di interi in {-1,0,+1}.
 * <B>(DA COMPLETARE VEDI DOMANDA 1)</B>
 */
public class Rotation {

	static private final Random rnd = new Random();
	
	static public List<Rotation> ALL_CLOCKWISE ; /* VEDI DOMANDA 2b */
	static public List<Rotation> ALL_SQUARE ; /* VEDI DOMANDA 2b */

	static public List<Rotation> all() {
		return new ArrayList<>(ALL_CLOCKWISE);
	}

	static public List<Rotation> allRandomly() {
		final List<Rotation> all = new ArrayList<>(ALL_CLOCKWISE);
		Collections.shuffle(all);
		return all;
	}

	static {
		ALL_CLOCKWISE = new ArrayList<Rotation>(8); // 3 x 3 - 1
		//     X--->
		// Y
		// |
		// V                            dx,dy
		ALL_CLOCKWISE.add(new Rotation( 0,-1)); // N  -> Nord
		ALL_CLOCKWISE.add(new Rotation(+1,-1)); // NE -> Nord-East
		
		ALL_CLOCKWISE.add(new Rotation(+1, 0)); // E  -> East
		ALL_CLOCKWISE.add(new Rotation(+1,+1)); // SE 
		
		ALL_CLOCKWISE.add(new Rotation( 0,+1)); // S
		ALL_CLOCKWISE.add(new Rotation(-1,+1)); // SW
		
		ALL_CLOCKWISE.add(new Rotation(-1, 0)); // W
		ALL_CLOCKWISE.add(new Rotation(-1,-1)); // NW
	}
	
	static {
		ALL_SQUARE = new ArrayList<Rotation>(4);
		
		ALL_SQUARE.add(new Rotation( 0,-1)); // N  -> Nord
		ALL_SQUARE.add(new Rotation(+1, 0)); // E  -> East 
		ALL_SQUARE.add(new Rotation( 0,+1)); // S
		ALL_SQUARE.add(new Rotation(-1, 0)); // W
	}
	
	static public Rotation random() {
		return ALL_CLOCKWISE.get(rnd.nextInt(ALL_CLOCKWISE.size()));
	}

	static public Rotation randomSquare() {
		return ALL_SQUARE.get(rnd.nextInt(ALL_SQUARE.size()));
	}
	
	static public Rotation random(Collection<Rotation> possible) {
		return RandomGenerator.randomlyChoose(possible);
	}

	/* una rotazione modella la direzione di uno 
	 * spostamento; delta puo' essere -1 , 0 , +1 */
	private int dx;

	private int dy;
	
	public Rotation(int dx, int dy) {
		this.dx = dx;
		this.dy = dy;
	}

	/**
	 * Crea un oggetto {@link Rotation} per spostarsi da una
	 * posizione ad un'altra
	 * @param src posizione di partenza
	 * @param dest posizione di arrivo
	 */
	public Rotation(Position src, Position dest) {
		this(
			unitProjection(dest.getX()-src.getX()),
			unitProjection(dest.getY()-src.getY())
		);
	}
	
	static final private int unitProjection(int delta) {
		return delta!=0 ? delta / Math.abs(delta) : 0;
	}
	
	public int getDx() {
		return this.dx;
	}

	public int getDy() {
		return this.dy;
	}
	
	/**
	 * @return la rotazione opposta alla presente
	 */
	public Rotation opposite() {
		return new Rotation(-this.getDx(), -this.getDy());
	}

	public int getDegrees() {
		double radianti = Math.atan2(this.getDy(), this.getDx());
        return (int) Math.toDegrees(radianti) + 90;
	}

	@Override
	public String toString() {
		return getClass().getSimpleName()+" "+getDx()+","+getDy();
	}

	@Override
	public int hashCode() 
	{
		return this.dx+this.dy*space.costanti.SimulationConstants.DIMENSIONE;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Rotation other = (Rotation) obj;
		return dx == other.dx && dy == other.dy;
	}
	
	

}
