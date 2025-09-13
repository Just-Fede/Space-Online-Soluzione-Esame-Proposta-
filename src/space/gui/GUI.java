package space.gui;

import static java.awt.Color.*;
import static java.awt.event.KeyEvent.VK_ESCAPE;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import static space.costanti.GUIConstants.BORDER_COLOR;
import static space.costanti.GUIConstants.BORDER_GAP;
import static space.costanti.GUIConstants.BRICK_IMG;
import static space.costanti.GUIConstants.DIM_CELLS;
import static space.costanti.GUIConstants.EXPLOSION_IMG;
import static space.costanti.GUIConstants.STATION_SCALE;
import static space.costanti.GUIConstants.SHIP_DIM;
import static space.costanti.GUIConstants.BULLET_DIM;
import static space.costanti.SimulationConstants.DIMENSIONE;
import static space.costanti.ImmaginiUtils.rotate;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.Set;

import javax.swing.JFrame;
import javax.swing.JPanel;

import space.Space;
import space.Position;
import space.Station;
import space.ship.TeamFactory;
import space.ship.Starship;
import space.ship.TeamFactory.Team;
import space.simulator.Simulator;
import space.simulator.Stats;
import space.Bomb;


public class GUI extends JPanel {

	final private Simulator simulator;

	final private JFrame jframe;

	GUI(final Simulator simulator) {
		TeamFactory.reset();
		this.simulator = simulator;
		this.jframe = new JFrame("ROB");		
		jframe.add(this);
		jframe.setDefaultCloseOperation(EXIT_ON_CLOSE);
		jframe.setSize(DIMENSIONE*DIM_CELLS, DIMENSIONE*DIM_CELLS + BORDER_GAP);
		jframe.setVisible(true);		
	}

	public void initkeyboardEventListeners(final Simulator simulator) {

		/* Gestione eventi associati alla tastiera: 
		 * Premi >ESC< per terminare la simulazione e stampare le statistiche */
		this.jframe.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				if (e.getKeyCode()==VK_ESCAPE) {
					final Space space = simulator.getSpace();
					new Stats().stampaStatisticheFinali(space);
					simulator.haltSimulation();
				}
			}
		});
	}

	public void drawTitleSummary(int passo, Space space) {
		final StringBuilder title = new StringBuilder("Step="+passo);
		for(Station station : space.getStations()) {
			final long lanciate = station.getBombs().size();
			title.append("; "+station.getType().getSimpleName()+":");
			title.append(" B="+lanciate);
			int numberOfThisType = 0;
			for(Starship s : space.getStarship())
				if (s.getClass()==station.getType())
					numberOfThisType++;
			title.append(" S="+numberOfThisType);
		}

		this.jframe.setTitle(title.toString());
	}

	@Override
	public void paintComponent(Graphics g) {
		g.setColor(BLACK);
		g.fillRect(0, 0, DIMENSIONE * DIM_CELLS, DIMENSIONE * DIM_CELLS);
		final Space space = this.simulator.getSpace();
		this.drawObstacles(g,space.getObstacles());
		g.setColor(YELLOW);

		for (Bomb bomb : space.getBombs()) {
			drawBomb(g, bomb);
		}

		for (Position c : space.getExplosions().keySet()) {
			drawExplosion(g, c);
		}

		for (Position p : space.getTrace().keySet()) {
			final Color color = space.getTraceColor(p);
			final int level = space.getTrace().get(p);
			drawTrace(g, p.getX(), p.getY(), color, level);
		}
		
		for(Station station : space.getStations()) {
			draw(g,station);
		}
		
		for (Starship ship : this.simulator.getAllShips()) {
			space.leaveTrace(ship.getTeam().getColor(), ship.getPosition());
			draw(g, ship);
		}	

	}

	private void drawBomb(Graphics g, Bomb bomb) {
		final int x = bomb.getPosition().getX();
		final int y = bomb.getPosition().getY();
		g.setColor(RED);
		g.fillOval(x*DIM_CELLS+DIM_CELLS/2-BULLET_DIM/2,
				   y*DIM_CELLS+DIM_CELLS/2-BULLET_DIM/2, 
				   BULLET_DIM, 
				   BULLET_DIM);
		
	}

	private void drawExplosion(Graphics g, Position position) {
		final Integer explosion = this.simulator.getSpace().getExplosionLevel(position);
		if (explosion==null) return;
		float scale = explosion.intValue();
		
		draw(g, EXPLOSION_IMG, position, scale);
	}

	private void draw(Graphics g, Station station) {
		final Team team = TeamFactory.getTeam(station.getType());
		draw(g, team.getStationImage(), station.getPosition(), STATION_SCALE);
		g.setColor(BLACK);
	}

	private void draw(Graphics g, Starship ship) {
        final Position pos = ship.getPosition();		
        
        BufferedImage image = (BufferedImage) ship.getImage();

		final int rotation = Math.round(ship.getRotation().getDegrees());
		image = rotate(image, rotation);
		g.setColor(WHITE); // tutti i testi in bianco
		drawText(g, pos, ship.toString());
		// compensa: in diagonale sembrano piu' piccoli
		final float scale = ( rotation % 90 == 0 ? 1.5f : 2 );
		draw(g, image, pos, scale);
	}

	private void drawText(Graphics g, Position c, String text) {
		final int x = c.getX();
		final int y = c.getY();
		int d = DIM_CELLS;
		int gx = x*d, gy = y*d;
        g.drawString(text, gx-d/2, gy - DIM_CELLS / 2);
	}

	private void draw(Graphics g, Image image, Position c) {
		final int x = c.getX();
		final int y = c.getY();
		int d = DIM_CELLS;
		int gx = x*d, gy = y*d;
		g.drawImage(image, gx, gy, d, d, null);		
	}

	private void draw(Graphics g, Image image, Position c, float scale) {
		final int x = c.getX();
		final int y = c.getY();
		int d = DIM_CELLS;
		int gx = Math.round(x*d-d*(scale-1)/2), gy = Math.round(y*d-d*(scale-1)/2);
		int size = Math.round(d*scale);
		g.drawImage(image, gx, gy, size, size, null);		
	}

	private void drawObstacles(Graphics g, Set<Position> obstacles) {
		for(Position c : obstacles) {
			drawObstacle(g, c.getX(), c.getY(), BORDER_COLOR); 
		}
	}

	private void drawObstacle(Graphics g, int x, int y, Color color) {
		g.setColor(color);
		draw(g, BRICK_IMG, new Position(x, y));
	}

	private void drawTrace(Graphics g, int x, int y, Color color, int level) {
		final Color dissipated = getDissipatedColor(color, level);
		drawTrace(g, x, y, dissipated);
	}

	private void drawTrace(Graphics g, int x, int y, Color color) {
		g.setColor(color);
		g.fillRect(x*DIM_CELLS+DIM_CELLS/2-SHIP_DIM/2,
				   y*DIM_CELLS+DIM_CELLS/2-SHIP_DIM/2, 
				   SHIP_DIM, 
				   SHIP_DIM);
	}

	private Color getDissipatedColor(Color originalColour, float level) {
	    float hsb[] = Color.RGBtoHSB( 
	    		originalColour.getRed(),
                originalColour.getGreen(),
                originalColour.getBlue(), null );
	    return Color.getHSBColor( hsb[0], hsb[1], Math.min( (float)(level + 25 )/ 100.0f , 1f) );
	}

}
