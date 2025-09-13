package space;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

import java.util.HashSet;
import java.util.Set;

import org.junit.Test;


/** 
 * MODIFICARE la classe {@link Position} affinche'
 * questi test abbiano successo
 */
public class PositionTest {

	@Test
	public void testEquals() {
		assertEquals("CORREGGERE", new Position(0,0), new Position(0,0));
	}
	
	@Test
	public void testSetDiPosizioni() {
		final Set<Position> insieme = new HashSet<>();
		final Position fratello = new Position(0,0);
		final Position gemello = new Position(0,0);
		assertNotSame(fratello, gemello);
		insieme.add(fratello);
		insieme.add(gemello);
		assertEquals("CORREGGERE: oggetti distinti ma stesse coordinate contano per 1!",
					 1, insieme.size());
	}

	
}
