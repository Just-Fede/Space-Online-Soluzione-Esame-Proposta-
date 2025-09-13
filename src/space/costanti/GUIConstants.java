package space.costanti;


import static java.awt.Color.*;

import static space.costanti.ImmaginiUtils.leggi;

import java.awt.Color;
import java.awt.image.BufferedImage;

public interface GUIConstants {

	// dimensione in px di una cella
	static final public int DIM_CELLS = 30;

	// bordo in px della finestra
	static final public int BORDER_GAP = 0;

	static final public int SHIP_DIM = 4;

	static final public int BULLET_DIM = DIM_CELLS/2;

	static final public int STATION_SCALE = 3;

	static final public Color BORDER_COLOR  = DARK_GRAY;
	
	static final public Color BOMB_COLOR = RED;

	static public BufferedImage EXPLOSION_IMG = leggi("boom.png");

	static public BufferedImage BRICK_IMG = leggi("cella.png");

	// Il colore che sarà rimpiazzato nell'immagine
	static public Color STATION_MARKER = new Color(255,255,255);

	static public String STATION_IMG_RESOURCE_NAME = "station.png";

	// Il colore che sarà rimpiazzato nell'immagine della navicella
	static public Color SHIP_MARKER = new Color(255,255,255);

	static public String SHIP_IMG_RESOURCE_NAME = "starship.png";
	
}

