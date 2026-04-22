package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class Objects implements ImageTile{

	private String name;
	private int layer;
	private Point2D position;
	
	public Objects(String name, int layer, Point2D position) {
		this.name = name;
		this.layer = layer;
		this.position = position;
	}
	
	@Override
	public String getName() {
		return name;
	}

	@Override
	public Point2D getPosition() {
		return position;
	}

	@Override
	public int getLayer() {
		return layer;
	}
	
	public abstract boolean blocksMovment();


	
	
}
