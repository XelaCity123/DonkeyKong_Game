package objects;

import pt.iscte.poo.utils.Point2D;

public class Bomb extends Objects {
	
	private Point2D position;
	private boolean apanha;
	
	

	public boolean isApanha() {
		return apanha;
	}

	public void setApanha(boolean apanha) {
		this.apanha = apanha;
	}

	public Bomb(Point2D position, boolean b) {
		super("Bomb",1, position);
		this.position = position;
		this.apanha = b;
	}
	
	@Override
	public Point2D getPosition() {
		return position;
	}

	

	@Override
	public boolean blocksMovment() {
		// TODO Auto-generated method stub
		return apanha;
	}



}
