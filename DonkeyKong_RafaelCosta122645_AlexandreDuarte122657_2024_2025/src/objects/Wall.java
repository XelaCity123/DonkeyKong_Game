package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Wall extends Objects{
	
	private Point2D position;

	public Wall(Point2D p) {
		super("Wall", 1, p);
		this.position = p;
	}
	
	@Override
	public boolean blocksMovment() {
	        return true; 
	}

	
	
}
