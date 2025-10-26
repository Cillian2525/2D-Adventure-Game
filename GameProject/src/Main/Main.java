package Main;

import javax.swing.JFrame;

public class Main {
	
	public static void main(String [] args) {
		
			JFrame window = new JFrame();
			GamePanel gamePanel = new GamePanel(); // gamePanel object
			
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // lets window close
			window.setResizable(false); // can't change window size
			window.setTitle("2D Game"); // title
			
			window.add(gamePanel);
			
			window.pack(); // fits window to preferred size of its subcomponents (=GamePanel)
			
			window.setLocationRelativeTo(null); // display window at centre of screen
			window.setVisible(true); // see window
			
			gamePanel.setUpGame(); // calling aSetter before start of game
			gamePanel.startGameThread(); // calling method
			
			
	}
}