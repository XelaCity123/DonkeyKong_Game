package pt.iscte.poo.game;

import pt.iscte.poo.gui.ImageGUI;

public class Main {
	
	private static int Dificulty = 3;  // escala de 1/5;

	public static void main(String[] args) {
		GameEngine engine = new GameEngine(Dificulty);
		ImageGUI gui = ImageGUI.getInstance();
		gui.setStatusMessage("Good luck!");
		gui.registerObserver(engine);
		gui.go();
		
	}
	
}
