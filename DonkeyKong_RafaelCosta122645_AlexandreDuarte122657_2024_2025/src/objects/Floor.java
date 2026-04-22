package objects;


import pt.iscte.poo.utils.Point2D;

public class Floor extends Objects {
	
	private Point2D position;
	
	public Floor(Point2D p) {
		super("Floor", 0, p);
		this.position = p;
	}
	
	public Point2D getPosition() {
		return position;
	}
	
	@Override
	public boolean blocksMovment() {
	    return false; 
	  }


}

