package space.simulator;

import java.util.Set;

import space.Space;
import space.ship.Starship;
import space.Rotation;
import space.Bomb;

public class LogicManager {

	final private Space space;

	public LogicManager(Space space) {
		this.space = space;
	}

	public void simulate(Starship ship, int step) {
		if (!ship.isArmato()) {
			/* sprovvisto di bomba ? */
			if (ship.nellaStazione()) {
				/* rientrato, carica la bomba e ricomincia da capo */
				ship.getStation().supplyBomb(ship);
			} else {
				/* bomba mancante: redireziona per rientrare verso la stazione */
				final Rotation versoStazione = new Rotation(ship.getPosition(),ship.getStation().getPosition());
				final Set<Rotation> possibili = getPossibleDirections(ship);
				if (possibili.contains(versoStazione)) {
					eseguiSpostamento(ship, versoStazione);
				}
				else {
					eseguiSpostamento(ship, Rotation.random(possibili));
				}
			}
		} else {
			/* rifornito di bomba: combatti! */
			if (ship.isArmato() && ship.shoot(step)) {
				shoot(ship);
			} else { /* niente da fare: scegli una rotazione per ridirezionarsi */
				/* calcola l'insieme delle possibili direzioni (senza urtare gli ostacoli) */
				final Set<Rotation> possibili = getPossibleDirections(ship);
				Rotation rotation = ship.getRotation();
				if (mustChangeDirection(ship, possibili) || ship.rotate(step)) {
					final Rotation newRotation = ship.rotate(possibili);
					/* ricontrolla che la scelta sia sensata: colpisco un ostacolo? */
					if (!possibili.contains(newRotation))
						throw new IllegalStateException("La rotazione scelta per "+ship+" non era tra quelle possibili:"
								+ " cosi' sbatte contro un ostacolo!\n"
								+ "\tPossibili: " + possibili + "\n"
								+ "\t   Decisa: " + newRotation + "\n");
					rotation = newRotation;
				}
				eseguiSpostamento(ship, rotation);
			}
		}
	}

	private void eseguiSpostamento(Starship ship, Rotation nuova) {
		if (nuova.equals(ship.getRotation()))
			ship.setPosition(ship.getPosition().trasla(ship.getRotation()));
		else ship.setRotation(nuova); // cambiare rotazione "costa" un passo
	}

	private void shoot(Starship ship) {
		final Bomb bomb = ship.getLoad();
		bomb.setDirection(ship.getRotation());
		bomb.setPosition(ship.getPosition());
		this.space.add(bomb);
		ship.setLoad(null);
	}

	private Set<Rotation> getPossibleDirections(Starship r) {
		return this.space.getPossibleRotations(r.getPosition());
	}
	
	private boolean mustChangeDirection(final Starship r, final Set<Rotation> possible) {
		return !possible.contains(r.getRotation());
	}

}
