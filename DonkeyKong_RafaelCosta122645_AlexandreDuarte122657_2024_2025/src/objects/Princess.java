package objects;

import pt.iscte.poo.utils.Point2D;

public class Princess extends Objects{
	
	private Point2D position;

	public Princess(Point2D p) {
		super("Princess", 1, p);
		this.position = p;
	}

	@Override
	public Point2D getPosition() {
		return position;
	}
	
	public boolean blocksMovment() {
        return false; 
	}

}

