package space.simulator;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

import space.Space;
import space.ship.Starship;
import space.Position;
import space.Bomb;

import static space.costanti.GUIConstants.BOMB_COLOR;

public class CollisionDetector {
	
	private Space space;

	public CollisionDetector(Space space) {
		this.space = space;
	}

	void handleCollision() {
		final Iterator<Bomb> bombIt = this.space.getBombs().iterator();
		final Set<Bomb> exploded = new HashSet<>();
		while (bombIt.hasNext()) {
			/* collisioni bombe/ostacolo */
			final Bomb bomb = bombIt.next();
			final Position position = bomb.getPosition();
			if (this.space.onObstacle(position)) {
				this.space.boom(position);
				// N.B. una bomba rischia di esplodere piu' di una volta cosi'
				exploded.add(bomb);
			} else { 
				/* collisioni bomba/navicella */
				final Iterator<Starship> shipIt = this.space.getStarship().iterator();
				while(shipIt.hasNext())  {
					final Starship ship = shipIt.next();
					// una bomba non deve mai collidere con il proprio lanciatore
					// ma può collidere con un altro membro della stessa squadra
					if (bomb.getShooter()==ship) continue;
					
					if (position.equals(ship.getPosition())) {
						this.space.boom(position);
						exploded.add(bomb);
						shipIt.remove();
						bomb.setHit(ship);
					}
				}
			}
			if (!exploded.contains(bomb)) {
				/* le bombe lasciano tracce durante il loro spostamento */
				this.space.leaveTrace(BOMB_COLOR, bomb.getPosition());
			}
		}
		this.space.getBombs().removeAll(exploded);
	}

}
