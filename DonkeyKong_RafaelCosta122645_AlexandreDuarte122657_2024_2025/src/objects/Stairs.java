package objects;


import pt.iscte.poo.utils.Point2D;

public class Stairs extends Objects{
	
	private Point2D position;

	public Stairs(Point2D p) {
		super("Stairs", 1, p);
		this.position = p;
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
