package space.simulator;

import static org.junit.Assert.*;

import java.util.Collections;

import java.util.HashSet;
import java.util.Set;

import java.util.SortedMap;

import org.junit.Before;
import org.junit.Test;

import space.Bomb;
import space.Space;
import space.ship.*;
import space.ship.TeamFactory.Team;

public class StatsTest {

	private Stats stats;
	
	private Space space;
	
	@Before
	public void setUp() throws Exception {
		this.stats = new Stats();
		this.space = new Space();
	}
	
	private Bomb makeAbomb(Starship lanciatore, Starship colpito) {
		final Bomb bomb = new Bomb(lanciatore);
		bomb.setHit(colpito);;
		return bomb;
	}

	@Test
	public void testSortTeams_noTeam() {
		final Set<Bomb> emptySet = Collections.<Bomb>emptySet();
		final SortedMap<Team, Integer> ranking = this.stats.sortTeams(emptySet);
		assertTrue(ranking.isEmpty());
	}

	@Test
	public void testSortTeams_unTeam() 
	{
		Set<Bomb> bombs = new HashSet<>();
		bombs.add(makeAbomb(new Scratchy(this.space),new Ringer(this.space)));
		assertEquals(1,this.stats.sortTeams(bombs).size());
		
	}

	@Test
	public void testSortTeams_dueTeam_diversiColpiti() 
	{
		Set<Bomb> bombs = new HashSet<>();
		
		bombs.add(makeAbomb(new Scratchy(this.space),new Ringer(this.space)));
		
		bombs.add(makeAbomb(new Ringer(this.space),new Scratchy(this.space)));
		bombs.add(makeAbomb(new Ringer(this.space),new Scratchy(this.space)));
		
		assertEquals(2,this.stats.sortTeams(bombs).size());
	}

	@Test
	public void testSortTeams_dueTeam_stessiColpiti() 
	{
		// Creare un insieme di bombe dove risujlta che due squadre 
		// distinte abbiano colpito lo stesso numero di avversari
		
		final Set<Bomb> dueSquadreStessiColpiti = new HashSet<>(); 
		
		// La prossima asserzione controlla che entrambe le squadre compaiono tra i risultati
		
		dueSquadreStessiColpiti.add(makeAbomb(new Scratchy(this.space),new Ringer(this.space)));
		
		dueSquadreStessiColpiti.add(makeAbomb(new Ringer(this.space),new Scratchy(this.space)));
		
		final SortedMap<Team, Integer> ranking = this.stats.sortTeams(dueSquadreStessiColpiti);
		
		assertEquals(2, ranking.size());
	}
	@Test
	public void testSortTeams_treTeam_diversiColpiti() 
	{
		final Set<Bomb> bombs = new HashSet<>(); 
		
		bombs.add(makeAbomb(new Scratchy(this.space),new Ringer(this.space)));
		
		bombs.add(makeAbomb(new Ringer(this.space),new Scratchy(this.space)));
		bombs.add(makeAbomb(new Ringer(this.space),new Scratchy(this.space)));
		bombs.add(makeAbomb(new Ringer(this.space),new Scratchy(this.space)));
		
		bombs.add(makeAbomb(new Squarer(this.space),new Scratchy(this.space)));
		bombs.add(makeAbomb(new Squarer(this.space),new Scratchy(this.space)));
		bombs.add(makeAbomb(new Squarer(this.space),new Scratchy(this.space)));
		
		assertEquals(3,this.stats.sortTeams(bombs).size());
	}

}
