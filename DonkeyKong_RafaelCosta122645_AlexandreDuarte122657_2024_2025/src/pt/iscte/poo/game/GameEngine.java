
package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;

import java.util.ArrayList;
import java.util.List;

import objects.Bomb;
import objects.FireBall;
import objects.Manel;
import objects.Objects;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {
	
	public List<Room> rooms = new ArrayList<>();
	public Room currentRoom;
	private int lastTickProcessed = 0;
	public Manel manel;
	private int currentLevel = 0;
	private int dificulty;
	private int bombTime = -1;
	private int bombs = 1;
	private String nome;
	private int timeE = 1;
	
	public GameEngine(int d) {
		rooms.add(Room.loadMap("room0.txt"));
		rooms.add(Room.loadMap("room1.txt"));
		rooms.add(Room.loadMap("room2.txt"));
		
		currentRoom = rooms.get(0);
		manel = new Manel(currentRoom.inicial, this);
		setLevel(0);
		dificulty = d;
		currentRoom.setDificulty(d);
		ImageGUI.getInstance().update();
	}
	
	@Override
	public void update(Observed source){
		
		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
			System.out.println("Keypressed " + k);
			if (Direction.isDirection(k)) {
				
				System.out.println("Direction! ");
				currentRoom.moveManel();
				currentRoom.printingMensege();
				currentRoom.DamageM();
				removeManel();
				
			}
			
			
			if(k == KeyEvent.VK_B && bombs == 1 && currentRoom.getBombs() > 0){
				Bomb b = new Bomb(manel.getPosition(), true);
				bombTime = 9;
				timeE = bombTime + 1;
				currentRoom.setBomb(b);
				currentRoom.objects.add(b);
				bombs--;
			}
		
			if(k == KeyEvent.VK_SPACE) {
				FireBall f = new FireBall(manel.getPosition());
				currentRoom.objects.add(f);
				manel.fireballs.add(f);
				currentRoom.setFireBall(f);
			}	
		}
			
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			processTick();
			
			if(lastTickProcessed > dificulty*(-10) + 80) {
				currentRoom.changeMeat();
			}
		}
		
		ImageGUI.getInstance().clearImages();
		ImageGUI.getInstance().addImages(currentRoom.objects);
		
		if(manel.getVidas() != 0)
			ImageGUI.getInstance().addImage(manel);
		ImageGUI.getInstance().update();
		}
	

	private void processTick() {
		System.out.println("Tic Tac : " + lastTickProcessed);
		lastTickProcessed++;
		
		currentRoom.lancaBanana(dificulty);
		currentRoom.falling();
		currentRoom.DamageD();
		currentRoom.DamageBana();
		currentRoom.DamageT();
		currentRoom.DamageBat();
		currentRoom.moveFire();
		removeManel();
		currentRoom.moveDonky();
		currentRoom.moveBat();
		goNext();
		
		if(bombTime > 0) {
			bombTime--;
			ImageGUI.getInstance().setStatusMessage("A bomba vai explodir em " + bombTime);
		} else if(bombTime == 0) {
			currentRoom.setTicks(timeE);
			ImageGUI.getInstance().setStatusMessage("A bomba explodiu");
			currentRoom.explode();
			bombTime = -1;
		}
			
		if(timeE > 0) {
			timeE--;
		}else if(timeE == 0) {
			currentRoom.objects.removeAll(getAfterExplode());
		}
	}
	
	public void setBombTime(int b) {
		this.bombTime = b;
	}
	
	public List<Objects> getAfterExplode(){
		return currentRoom.afterExplode;
	}
	
	
	public void removeManel() {
		int temp;
		if(manel.getLife() < 0 ) 
			if(manel.getVidas() > 1) {
				manel.setVidas(manel.getVidas() - 1);			
				temp = manel.getVidas();
				ImageGUI.getInstance().removeImage(manel);
				ImageGUI.getInstance().setStatusMessage("So tens " + manel.getVidas() + " vidas");	
				
				manel = new Manel(currentRoom.inicial,this);
				manel.setVidas(temp);
				currentRoom.setManel(manel);
			}else {
				manel.setVidas(0);
				ImageGUI.getInstance().showMessage("Derrota","Ficas-te sem vidas");
				ImageGUI.getInstance().dispose();
			}
	}
	
	public void setLevel(int i) {
	    ImageGUI.getInstance().clearImages();
	    
	    if (i < 0 || i >= rooms.size()) 
	        System.out.println("Nível inválido ou jogo concluído!");
	    currentRoom = rooms.get(i);
	    currentLevel = i;

	    manel.setPosition(currentRoom.inicial);

	    currentRoom.setManel(manel);
	    ImageGUI.getInstance().addImages(currentRoom.objects);
	    ImageGUI.getInstance().addImage(manel);
	    ImageGUI.getInstance().update();
	    i++;
	}
	
	public void goNext() {
		if(!(currentRoom.getDoor()==null)) {
			if(currentRoom.getDoor().getPosition().equals(currentRoom.getManel().getPosition())){
				setLevel(currentLevel + 1);
			}
		}else {
			if(currentRoom.getPrincess().getPosition().equals(currentRoom.getManel().getPosition())){	
					nome = ImageGUI.getInstance().showInputDialog("Vitoria","Escreve o teu nome");
				try {
					WriterFilr.update("Top_10", lastTickProcessed, nome); 
	            } catch (FileNotFoundException e) {
	                System.err.println("Ficheiro não encontrado: " + e.getMessage());
	            }
				System.exit(0);
			}
		}
	}
	
}