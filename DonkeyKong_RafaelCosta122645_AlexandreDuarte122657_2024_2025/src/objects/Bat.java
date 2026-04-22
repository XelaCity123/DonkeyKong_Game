package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class Bat extends Objects {

	private Point2D position;
	public int damage = 35;
	private Room r;
	
	
	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public Bat(Point2D p, Room r) {
		super("Bat",2, p);
		this.position = p;
		this.r = r;
	}
	
	@Override
	public Point2D getPosition() {
		return position;
	}
	
	public Point2D nextPosition() {
		return position.plus(Direction.randomX().asVector());
	}
	
	public void move() {	
		Point2D position2 = position;
		Point2D position3 = position.plus(new Vector2D(0,1));
		
		position = position.plus(Direction.randomX().asVector());
		if(position.getX() < 0 || position.getX() > 9) {
			position = position2;
		}
		for(Objects o : r.objects) {
			if(o instanceof Bat) {
				
			}else if(o.getPosition().equals(position) && o.blocksMovment() == true) {
				position = position2;
			}
			if(o instanceof Stairs) {
				Stairs s = (Stairs) o;
				if(s.getPosition().equals(position3)) {
					position = position3;
				}
			}
		}
		
	}

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return true;
	}

	


}
