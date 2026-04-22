package objects;

import pt.iscte.poo.utils.Point2D;

public class Explode extends Objects{

	Point2D position;
	
	public Explode(Point2D position) {
		super("Fire_old", 2, position);
		this.position = position;
	}

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return false;
	}

}
