package space;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;


/** 
 * MODIFICARE la classe {@link Rotation} affinche'
 * questi test abbiano SEMPRE successo
 */
public class RotationTest {

	private Rotation se;

	private Rotation nw;

	private Rotation est;

	private Rotation west;

	@Before
	public void setUp() throws Exception {
		this.se = new Rotation(+1, +1); // south - east
		this.nw = new Rotation(-1, -1); // north - west
		this.est  = new Rotation(+1,0);
		this.west = new Rotation(-1,0);
	}

	@Test
	public void testRotationEquivalence() {
		assertEquals("CORREGGERE", new Rotation(1,1), new Rotation(1,1));
		assertNotEquals("CORREGGERE", new Rotation(-1,1), new Rotation(1,-1));
	}

	@Test
	public void testOppositeRotation() {
		assertEquals("CORREGGERE", this.se, this.nw.opposite());
		assertEquals("CORREGGERE", this.nw, this.se.opposite());
		assertEquals("CORREGGERE", this.est, this.west.opposite());
		assertEquals("CORREGGERE", this.west, this.est.opposite());
	}

}
