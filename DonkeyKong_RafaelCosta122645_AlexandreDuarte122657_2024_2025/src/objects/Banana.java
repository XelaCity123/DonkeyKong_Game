package objects;




import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public class Banana extends Objects{

	private Point2D position;
	public int damage = 20;
	private Room r;
	
	public Banana(Point2D p, Room r) {
		super("Banana", 2, p);
		this.position = p;
		this.r = r;
	}
	
	@Override
	public Point2D getPosition() {
		return position;
	}
	
	
	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public void move() {
			position = position.plus(new Vector2D(0,1));
	}

	@Override
	public boolean blocksMovment() {
		return false;
	}	

}
