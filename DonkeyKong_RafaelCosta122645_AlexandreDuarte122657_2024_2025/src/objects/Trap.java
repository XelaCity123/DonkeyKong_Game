package objects;

import pt.iscte.poo.utils.Point2D;

public class Trap extends Objects{
	
	private Point2D position;
	public int damage = 15;

	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public Trap(Point2D p) {
		super("Trap", 2, p);
		this.position = p;
	}
	
	@Override
	public Point2D getPosition() {
		return position;
	}

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return true;
	}


}