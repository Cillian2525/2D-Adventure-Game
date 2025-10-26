package Main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import object.SuperObject;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable{
	
	// SCREEN SETTINGS
	
	final int originalTileSize = 16; // 16x16 tile (standard size for 2D games)
	final int scale = 3; // used for higher resolution pcs
	
	public final int tileSize = originalTileSize * scale; // 16 * 3 = 48 tiles
	public final int maxScreenCol = 16; // 16 tiles vertically
	public final int maxScreenRow = 12; // 12 tiles horizontally
	
	public final int screenWidth = tileSize * maxScreenCol; // 768 pixels
	public final int screenHeight = tileSize * maxScreenRow; // 576 pixels
	
	// WORLD SETTINGS (changeable)
	// number of col/row in world map file
	public final int maxWorldCol = 50;
	public final int maxWorldRow = 50;
	
	// SETTING FPS
	int FPS = 60;
	
	
	// SYSTEM
	TileManager tileM = new TileManager(this);
	KeyHandler keyH = new KeyHandler(); // instantiate new KeyHandler
	Sound music = new Sound();
	Sound se = new Sound();
	public CollisionChecker collisionC = new CollisionChecker(this);
	public AssetSetter aSetter = new AssetSetter(this);
	public UI ui = new UI(this);
	Thread gameThread; // something you can start and stop. keeps program running once started
	
	//ENTITY AND OBJECT
	public Player player = new Player(this, keyH);
	public SuperObject obj[] = new SuperObject[10]; // 10 items can be displayed in world at once
													// too many objectd can slow down game
	
	// constructor
	public GamePanel() {
		this.setPreferredSize(new Dimension(screenWidth, screenHeight)); // size of panel
		this.setBackground(Color.white); // set background colour
		this.setDoubleBuffered(true); // drawing done in offscreen painting buffer (improves rendering)
		this.addKeyListener(keyH); // recognises key input now
		this.setFocusable(true); // game panel can be focused to receive key input
	}
	
	public void setUpGame() {
		
		aSetter.setObject();
		playMusic(0);
	}
	
	public void startGameThread() {
		gameThread = new Thread(this); // instantiating a thread
		gameThread.start(); // auto calls run method
	}

	@Override
	public void run() { // creating game loop
		
		double drawInterval = 1000000000/FPS; // 1 second (in nanoseconds) over FPS for 60 fps - 0.016666 seconds
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		long timer = 0; // for fps
		int drawCount = 0; // for fps
		
		while(gameThread != null) {
			
			currentTime = System.nanoTime(); // checking current system time
			
			delta += (currentTime - lastTime) / drawInterval;
			timer += (currentTime - lastTime); // time past since last interval
			lastTime = currentTime; // resetting for next interval
			
			if(delta >= 1) {
				// two things for game loop to do
				// 1 UPDATE charcter position
				update();
				
				// 2 DRAW screen with new information (60fps, draw 60 times per second)
				repaint(); // not paintComponent for some reason
				delta--;
				drawCount++;
			}
			if(timer >= 1000000000) {
				drawCount = 0; //reset
				timer = 0; //reset
			}
		}
		
	}
	public void update() { // used for changing player position
		
		player.update();
		
	}
	public void paintComponent(Graphics g) { // used for calling all draw methods
		
		super.paintComponent(g); // must be said after Graphics g
		
		Graphics2D g2 = (Graphics2D)g; // Changes g to graphics2D
										// Graphics 2d class extends graphics class for more functions
		// TILE
		tileM.draw(g2); // before player.draw so tiles are behind player
		
		// OBJECT
		for(int i = 0; i < obj.length; i++) { // scans through onj array
			if(obj[i] != null) {
				obj[i].draw(g2, this);
			}
			
		}
		
		// PLAYER
		player.draw(g2);
		
		// UI
		ui.draw(g2); // called after player and tile so it appears ahead of it
		
		g2.dispose(); // saving memory
	}
	
	public void playMusic(int i) { // continuously playing sound
		
		music.setFile(i);
		music.play();
		music.loop();
	}
	public void stopMusic() {
		
		music.stop();
	}
	public void playSE(int i) { // play sound 1 time for sound effects
		
		se.setFile(i);
		se.play();
	}
}










