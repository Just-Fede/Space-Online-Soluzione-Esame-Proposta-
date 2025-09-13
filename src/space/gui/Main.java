package space.gui;

import space.simulator.Simulator;


public class Main {

	public static void main(String[] args) throws Exception {

		final Simulator simulatore = new Simulator();
		final GUI gui = new GUI(simulatore);
		gui.initkeyboardEventListeners(simulatore);
		simulatore.setGUI(gui);
		simulatore.simulate();
	}

}
