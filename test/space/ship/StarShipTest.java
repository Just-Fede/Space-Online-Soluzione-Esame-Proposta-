package space.ship;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import space.Space;
import space.Position;
import space.Rotation;

/** 
 * Controllare che questi test abbiano SEMPRE successo sia
 * prima che dopo aver operato le modifiche suggerite<BR/>
 */
public class StarShipTest {

	private Space space;
	
	@Before
	public void setUp() throws Exception {
		this.space = new Space(5); // 5x5 come segue:
		//   01234
		// 0 *****
		// 1 *   *
		// 2 * X *   // N.B. il centro ha coordinate (2,2)
		// 3 *   *
		// 4 *****
	}

	
	@Test
	public void testIdProgressiviPerIlPrimoTipoDinamico() 
	{
		
		new Scratchy(this.space).getTeam().resetId();
		
		assertEquals(0,new Scratchy(this.space).getId());
		assertEquals(1,new Scratchy(this.space).getId());
		assertEquals(2,new Scratchy(this.space).getId());
	}

	@Test
	public void testIdProgressiviPerAltroTipoDinamico() 
	{
		
		new Scratchy(this.space).getTeam().resetId();
		
		assertEquals(0,new Scratchy(this.space).getId());
		assertEquals(1,new Scratchy(this.space).getId());
		assertEquals(2,new Scratchy(this.space).getId());
		
		new Ringer(this.space).getTeam().resetId();
		
		assertEquals(0,new Ringer(this.space).getId());
		assertEquals(1,new Ringer(this.space).getId());
		assertEquals(2,new Ringer(this.space).getId());
	}

	@Test
	 // N.B. RIDENOMINARE questo test-case - VEDI DOMANDA 4b
	public void testShoot() 
	{
		Starship s1 = new Scratchy(this.space);
		s1.setPosition(new Position(1,1));
		s1.setRotation(new Rotation(1,0));
		
		
		Starship s2 = new Ringer(this.space);
		s2.setPosition(new Position(2,1));
		
		this.space.getStarship().add(s1);
		this.space.getStarship().add(s2);
		
		assertTrue(s1.shoot(0));
	}


}
