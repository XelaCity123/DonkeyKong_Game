package objects;

import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class FireBall extends Objects{
	
	Point2D position;
	int demage = 15;

	public FireBall(Point2D p) {
		super("Fire",2, p);
		this.position = p;
	}
	
	public int getDemage() {
		return demage;
	}
	
	@Override
	public Point2D getPosition() {
		return position;
	}
	
	public void move() {
		position = position.plus(new Vector2D(0,-1));
	}

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return false;
	}

}
