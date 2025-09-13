package space.ship;

import java.util.Set;

import space.Rotation;
import space.Space;

public class Squarer extends Starship
{

	private boolean hasRotate;
	
	public Squarer(Space space)
	{
		super(space);
		this.hasRotate = false;
	}

	@Override
	public boolean rotate(int step) 
	{
		if(this.hasRotate)
			this.hasRotate = false;
		else 
			this.hasRotate = true;
		
		return this.hasRotate;
	}

	@Override
	public Rotation rotate(Set<Rotation> possible) 
	{
		 // DA CAMBIARE VEDI DOMANDA 2b & 2d
		Rotation succ;
		
		if(space.Rotation.ALL_SQUARE.contains(this.getRotation()))
		{
			succ = space.Rotation.ALL_SQUARE.get((space.Rotation.ALL_SQUARE.indexOf(this.getRotation())+1)%4);
			
			if(possible.contains(succ))
				return succ;
		}
		
		return space.Rotation.random(possible);
	}
	
}
