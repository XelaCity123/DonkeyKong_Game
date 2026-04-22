package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;

public class Meat extends Objects{
	
	
	private Point2D position;
	private int heal = 50;
	public boolean state = true;
	
	
	public Meat(String s, Point2D p) {
		super(s, 1, p);
		this.position = p;
	}
	
	public Point2D getPosition() {
		return position;
	}
	
	public int getHeal() {
		return heal;
	}
	
	public void setHeal(int heal) {
		this.heal = heal;
	}

	public boolean isState() {
		return state;
	}

	public void setState(boolean state) {
		this.state = state;
	}

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return false;
	}


	
	

}
