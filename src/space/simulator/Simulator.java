package space.simulator;

import static space.costanti.SimulationConstants.DIMENSIONE;
import static space.costanti.SimulationConstants.DURATA_SIMULAZIONE;
import static space.costanti.SimulationConstants.NUMERO_PER_TIPOLOGIA;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import javax.swing.SwingUtilities;

import space.Space;
import space.Position;
import space.Bomb;
import space.costanti.SimulationConstants;
import space.gui.GUI;
import space.ship.*;

public class Simulator {

	final private Space space;

	private int step;

	private GUI gui;

	final private CollisionDetector detector;

	final private LogicManager handler;
	
	public Simulator() {
		this(DIMENSIONE);
	}

	public Simulator(int dim) {
		this.space = new Space(dim);
		this.detector = new CollisionDetector(this.space);
		this.handler = new LogicManager(this.space);
		this.step = 0;
		this.initStarships();
	}

	private void initStarships() {
		/* DA RIFATTORIZZARE VEDI DOMANDA 2 */
		for(int i=0; i<NUMERO_PER_TIPOLOGIA; i++) {
			this.space.getStarship().add(new Scratchy(this.getSpace()));
			this.space.getStarship().add(new Ringer(this.getSpace()));
			this.space.getStarship().add(new Squarer(this.getSpace()));
		}
	}
	
	public List<Starship> getAllShips() {
		return this.space.getStarship();
	}

	public void setGUI(GUI gui) {
		this.gui = gui;
	}

	public Space getSpace() {
		return this.space;
	}

	public int getStep() {
		return this.step;
	}

	public void simulate() {

		for(this.step=0; this.step<DURATA_SIMULAZIONE; this.step++) {
			simulateStarships();
			
			simulateBombs();			

			this.detector.handleCollision();
			
			simulateExplosion();
			
			simulateTraces();
			
			updateStats();

			pause();
		}
		/**
		 * Termina la simulazione corrente stampando le statistiche finali
		 */
		new Stats().stampaStatisticheFinali(this.getSpace());

		haltSimulation();
	}

	
	private void simulateExplosion() {
		for(Position c : new HashSet<>(this.getSpace().getExplosions().keySet()))
			this.space.incExplosionLevel(c);
	}

	private void simulateStarships() {
		Collections.shuffle(this.getAllShips());
		for(Starship ship : this.getAllShips()) {
			this.handler.simulate(ship, this.getStep());
		}
	}

	private void simulateBombs() {
		final ArrayList<Bomb> list = new ArrayList<>(this.getSpace().getBombs());
		Collections.shuffle(list);
		for(Bomb b : list) {
			b.setPosition(b.getPosition().trasla(b.getDirection()));
		}
	}

	private void simulateTraces() {
		this.space.traceDissipation();
	}
	private void updateStats() {
		this.gui.drawTitleSummary(this.step, space);
	}

	private void pause() {
		this.updateGui();

		try {
			Thread.sleep(SimulationConstants.RITMO);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	private void updateGui() {
		SwingUtilities.invokeLater( new Runnable() {			
			@Override
			public void run() {
				Simulator.this.gui.repaint();
			}
		});
	}
		
	
	/**
	 * Termina la partita corrente
	 */
	public void haltSimulation() {
		System.exit(-1);
	}

}
