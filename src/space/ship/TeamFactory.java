package space.ship;

import static java.awt.Color.*;
import static space.costanti.GUIConstants.STATION_IMG_RESOURCE_NAME;
import static space.costanti.GUIConstants.STATION_MARKER;
import static space.costanti.GUIConstants.SHIP_IMG_RESOURCE_NAME;
import static space.costanti.GUIConstants.SHIP_MARKER;
import static space.costanti.ImmaginiUtils.leggi;
import static space.costanti.ImmaginiUtils.ricolora;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import space.Station;

public class TeamFactory {
	
	private static TeamFactory singleton = new TeamFactory();

	// N.B. unica istanza condivisa
	public static TeamFactory getSingleton() { return singleton; }

	private Map<Class<? extends Starship>, Team>  type2team = new HashMap<>();

	private TeamFactory() {
		/* DA MODIFICARE - VEDI DOMANDA 2 */
		this.type2team.put(Scratchy.class, new Team(Scratchy.class, WHITE));
		this.type2team.put(Ringer.class, new Team(Ringer.class, YELLOW));
		this.type2team.put(Squarer.class, new Team(Squarer.class, GREEN));
	}

	public static Team getTeam(Class<?> type) {
		return singleton.type2team.get(type);
	}

	public static void reset() {
		/* ne ricrea un altro nuovo di zecca ... */
		singleton = new TeamFactory();
	}

	public Set<Class<? extends Starship>> getAllTeams() {
		return this.type2team.keySet();
	}
	
	/**
	 * Modella una squadra (<EM>team</EM>).
	 * Di questa conserva il prossimo id progressivo da assegnare,
	 * ed il {@link Color} associato ai {@link Starship} ed ai
	 * {@link Station} 
	 */
	public static class Team {
		
		private Class<? extends Starship> type;
		
		private int progId = 0;
		
		private Color color;

		private BufferedImage shipImg;

		private BufferedImage stationImg;
		
		public Team(Class<? extends Starship> type, Color color) {
			this.type = type;
			this.color = color;
			this.progId = 0;
			this.shipImg = ricolora(leggi(SHIP_IMG_RESOURCE_NAME), SHIP_MARKER, color);
			this.stationImg = ricolora(leggi(STATION_IMG_RESOURCE_NAME), STATION_MARKER, color);
		}
		
		public void resetId()
		{
			this.progId = 0;
		}
		
	    public int nextProg() {
	    	return this.progId++;
	    }
		
		public Color getColor() {
			return this.color;
		}
		
		public Class<? extends Starship> getType() {
			return this.type;
		}
		
		public Image getShipImage() {
			return this.shipImg;	
		}

		public Image getStationImage() {
			return this.stationImg;	
		}
		
		@Override
		public String toString() {
			return getType().getSimpleName();
		}

	}
	
}
