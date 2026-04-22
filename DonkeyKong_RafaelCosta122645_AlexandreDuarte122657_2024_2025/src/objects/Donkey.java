package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Donkey extends Objects {
	
	public Point2D position;
	public List<Banana> bananas;
	public int life = 100;
	public int damage = 15;
	public Room r;

	public Donkey(Point2D p, Room r) {
		super("DonkeyKong", 1, p);
		this.position = p;
		this.bananas = new ArrayList<>();
		this.r = r;
	}
	
	public int getLife() {
		return life;
	}

	public void setLife(int life) {
		this.life = life;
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
	
	public Point2D nextPosition() {
		return position.plus(Direction.randomX().asVector());
	}

	public void move() {
		
		Point2D position2 = position;
		position = position.plus(Direction.randomX().asVector());
		if(position.getX() < 0 || position.getX() > 9) {
			position = position2;
		}
		
		for(Objects o : r.objects) {
			if(o instanceof Donkey) {
				
			}else if(o.getPosition().equals(position) && o.blocksMovment()== true)
				position = position2;
		}
		
		if(r.getManel().getPosition().equals(position)) {
			position = position2;
		}
	}

	@Override
	public boolean blocksMovment() {
		return true;
	}

	
	

}


