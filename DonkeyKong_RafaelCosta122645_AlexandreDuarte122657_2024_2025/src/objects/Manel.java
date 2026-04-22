package objects;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;

import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class Manel extends Objects{

	public Point2D position;
	private int life = 100;
	private int damage = 10;
	private int vidas = 3;
	public GameEngine g;
	public List<FireBall> fireballs;
	
	public Manel(Point2D p, GameEngine gameEngine){
		super("JumpMan", 1, p);
		position = p;
		this.g = gameEngine;
		this.fireballs = new ArrayList<>();
		
	}
	public int getDamage() {
		return damage;
	}
	
	public void setDamage(int damage) {
		this.damage = damage;
	}

	public Point2D getPosition() {
		return position;
	}
	
	public Point2D nextPosition() {
		return position.plus(Direction.directionFor(ImageGUI.getInstance().keyPressed()).asVector());
	}
	
	public int getVidas() {
		return vidas;
	}

	public void setVidas(int vidas) {
		this.vidas = vidas;
	}
	public int getLife() {
		return life;
	}
	
	public void setLife(int life) {
		this.life = life;
	}
	
	public void setPosition(Point2D p) {
		this.position = p;
	}
	public void move() {
	
		Point2D position2 = position;
		position = position.plus(Direction.directionFor(ImageGUI.getInstance().keyPressed()).asVector());
		
		if(position.getX() < 0 || position.getY() < 0 || position.getX() > 9 || position.getY() > 9) {
			position = position2;
		}
		
		for(Objects o : g.currentRoom.objects) {
			if(o.getPosition().equals(position) && o.blocksMovment()==true) {
				position = position2;
			}
			if(o instanceof Floor) {
				Floor f = (Floor) o;
				if(f.getPosition().equals(position2) && ImageGUI.getInstance().keyPressed() == KeyEvent.VK_UP) {
					position = position2;
				}
			}
		}
	}
	
	public void fall() {
		
		Point2D position2 = position.plus(new Vector2D(0,1));
		
		for(Objects o : g.currentRoom.objects) {
			if(o instanceof Floor) {
				Floor f = (Floor) o;
				if(f.getPosition().equals(position2)) {
					position = position2;
				}
			}
		}
	}

	@Override
	public boolean blocksMovment() {
		return true;
	}
	
	

}


