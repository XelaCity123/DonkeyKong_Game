package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Sword extends Objects{
	
	private Point2D position;
	public int damage = 15;

	public Sword(Point2D p) {
		super("Sword", 1, p);
		this.position = p;
	}
	
	public int getDamage() {
		return damage;
	}
	
	public void setDamage(int damage) {
		this.damage = damage;
	}

	@Override
	public Point2D getPosition() {
		return position;
	}

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return false;
	}


}
