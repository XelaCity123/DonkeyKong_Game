package objects;

import pt.iscte.poo.utils.Point2D;

public class SecretTrap extends Objects{

	private Point2D position;
	public int damage = 15;
	
	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public SecretTrap(String s, Point2D position) {
		super(s, 1, position);
		this.position = position;
	}
	
	@Override
	public Point2D getPosition() {
		return position;
	}

	@Override
	public boolean blocksMovment() {
		return true;
	}


}
