package space.simulator;


import java.util.*;

import space.Space;
import space.Station;
import space.ship.Starship;
import space.ship.TeamFactory.Team;
import space.Bomb;

public class Stats {

	synchronized public void stampaStatisticheFinali(Space space) {

		/* tutte le bombe, di qualsiasi provenienza */
		final Set<Bomb> bombe = new HashSet<>();

		/* ELABORA STATISTICHE RAGGRUPPATE PER STAZIONE */

		for(Station station : space.getStations()) {
			final Set<Bomb> lanciate = station.getBombs();
			bombe.addAll(lanciate);
			System.out.println("******** "+station.getType().getSimpleName()+" *******");
			System.out.println("Bombe sparate da "+station.getType().getSimpleName()+": " + lanciate.size());
			System.out.println();

		}
		System.out.println();
		System.out.println("*****************************");		

		/* ELABORA STATISTICHE COMPLESSIVE (TUTTI LE STAZIONI) */

		// VEDI DOMANDA 3
		System.out.println("Classifica finale per colpi inferti agli avversari:");
		final SortedMap<Team,Integer> classifica = sortTeams(bombe);
		stampaClassifica(classifica);
		System.out.println("-----------------------------");
		System.out.println();

	}


	/**
	 * @param bombs - tutti i colpi lanciati sul campo di battaglia
	 *            
	 * @return una mappa che per ogni squadra {@link Team} di {@link Starship} riporta il numero di {@link Bomb}
	 *         che hanno lanciato colpendo un avversario
	 */
	public SortedMap<Team, Integer> sortTeams(final Collection<Bomb> bombs) 
	{
		// DA COMPLETARE VEDI DOMANDA 3a
		Map<Team, Integer> mappa = new HashMap<>();

		for(Bomb b : bombs)
		{
			Team t = b.getShooter().getTeam();

			if(b.getHit() != null)
			{
				if(mappa.containsKey(t))
					mappa.put(t,mappa.get(t)+1);
				else 
					mappa.put(t, 1);
			}
		}

		SortedMap<Team, Integer> classifica = new TreeMap<>( new Comparator<Team>() 
		{
			@Override
			public int compare(Team t1, Team t2)
			{
				int cmp = mappa.get(t2).compareTo(mappa.get(t1));

				if(cmp == 0)
					cmp = t1.toString().compareTo(t2.toString());

				return cmp;
			}
		});

		classifica.putAll(mappa);
		
		return classifica;
	}

	/**
	 * <EM>N.B. UTILE PER STAMPARE RISULTATI</EM>
	 * @param ranking - per ciascuna Squadra il numero di avversari colpiti
	 */
	private void stampaClassifica(SortedMap<Team,Integer> ranking) {
		if (ranking==null) return;
		int i=1;
		for(final Team team : ranking.keySet()) {
			final Integer colpiti = ranking.get(team);
			final int distrutti = ( colpiti==null ? 0 : colpiti );
			System.out.println(i+") "+team+" -- "+distrutti);
			i++;
		}
	}
}
