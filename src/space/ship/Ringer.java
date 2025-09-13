package space.ship;

import java.util.Set;

import space.Rotation;
import space.Space;

public class Ringer extends Starship
{

	boolean hasRotate;
	
	public Ringer(Space space) 
	{
		super(space);	
		this.hasRotate = false;
	}
	
	@Override
	public boolean rotate(int step) 
	{
		 // DA CAMBIARE VEDI DOMANDA 2b & 2d
		if(!(this.hasRotate))
			this.hasRotate = true;
		
		else this.hasRotate = false;
		
		return this.hasRotate;
	}

	@Override
	public Rotation rotate(Set<Rotation> possible) 
	{
		 // DA CAMBIARE VEDI DOMANDA 2b & 2d
		
		Rotation succ;
		
		for(Rotation r : space.Rotation.ALL_CLOCKWISE)
		{
			if(r.equals(this.getRotation()))
			{
				succ = space.Rotation.ALL_CLOCKWISE.get((space.Rotation.ALL_CLOCKWISE.indexOf(r)+1)%8);
				
				if(possible.contains(succ))
					return succ;
				
				else return Rotation.random(possible);
			}
		}
		
		return Rotation.random(possible);
	}

}
