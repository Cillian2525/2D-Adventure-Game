package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import Main.GamePanel;
import Main.KeyHandler;

public class Player extends Entity {
	
	GamePanel gp;
	KeyHandler keyH;
	
	// variables to determine where we draw character on the screen
	public final int screenX;
	public final int screenY;
	public int hasKey = 0; // how many keys player has at any moment
	
	public Player(GamePanel gp, KeyHandler keyH) {
		this.gp = gp;
		this.keyH = keyH;
		
		// setting character in centre of screen
		// values dont change as the background is moving,not the character
		// subtract half a tileSize to properly centre character
		screenX = gp.screenWidth/2 - (gp.tileSize/2);
		screenY = gp.screenHeight/2 - (gp.tileSize/2);
		
		solidArea = new Rectangle(12, 16, 24, 32); // instantiate hitbox (total sprite is 48x48)
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;	
		
		setDefaultValues();
		getPlayerImage();
	}
	public void setDefaultValues() {
		// variables for players position on world map
		// starting position for 50x50 map
		// change these values if I make my own map
		worldX = gp.tileSize * 23; 
		worldY = gp.tileSize * 21;
		speed = 4;
		direction = "down"; // setting default direction
	}
	public void getPlayerImage() { // getting actual sprites
		try {
			down1 = ImageIO.read(getClass().getResourceAsStream("/Player/down1.png"));
			down2 = ImageIO.read(getClass().getResourceAsStream("/Player/down2.png"));
			left1 = ImageIO.read(getClass().getResourceAsStream("/Player/left1.png"));
			left2 = ImageIO.read(getClass().getResourceAsStream("/Player/left2.png"));
			right1 = ImageIO.read(getClass().getResourceAsStream("/Player/right1.png"));
			right2 = ImageIO.read(getClass().getResourceAsStream("/Player/right2.png"));
			up1 = ImageIO.read(getClass().getResourceAsStream("/Player/up1.png"));
			up2 = ImageIO.read(getClass().getResourceAsStream("/Player/up2.png"));
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
	public void update() { // this gets called 60 times per second
		
		// following if statement ensures spriteCounter doesnt increment unless keyboard input given 
		if(keyH.upPressed == true || keyH.downPressed == true
				|| keyH.leftPressed == true || keyH.rightPressed == true) {
			
			if(keyH.upPressed == true) {
				direction = "up";
			}
			else if(keyH.downPressed == true) {
				direction = "down";
			}
			else if(keyH.leftPressed == true) {
				direction = "left";
			}
			else if(keyH.rightPressed == true) {
				direction = "right";
			}
			
			// CHECK TILE COLLISION
			collisionOn = false;
			gp.collisionC.checkTile(this);
			
			// CHECK OBJECT COLLISION
			int objIndex = gp.collisionC.checkObject(this, true);
			pickUpObject(objIndex);
			
			// IF COLLISION IS FALSE, PLAYER CAN MOVE
			if(collisionOn == false) {
					switch(direction) {
					case "up":
						worldY -= speed;
						break;
					case "down":
						worldY += speed;
						break;
					case "left":
						worldX -= speed;
						break;
					case "right":
						worldX += speed;
						break;
					}
			}
			
			
			spriteCounter++; // sprite counter increases 60 times per second
			
			
			// code to make spriteNum change from 1 to 2 and vice versa 6 times per second
			if(spriteCounter > 10) {
				if(spriteNum == 1) {
					spriteNum = 2;
				}
				else if(spriteNum == 2) {
					spriteNum = 1;
				}
				spriteCounter = 0;
			}
			
		}
	}
	
	public void pickUpObject(int i) {
		
		if(i != 999) {
			
			String objectName = gp.obj[i].name;
			
			switch(objectName) {
			case "Key":
				gp.playSE(1);
				hasKey++;
				gp.obj[i] = null;
				break;
			case "Door":
				if(hasKey > 0) {
					gp.playSE(3);
					gp.obj[i] = null;
					hasKey--;
					gp.ui.showMessage("door opened");
				} else {
					gp.ui.showMessage("key required");
				}
				break;
			case "Boots":
				gp.playSE(2);
				speed += 2;
				gp.obj[i] = null; // removing boots after you pick them up
				gp.ui.showMessage("speed boots");
				break;
			case "Chest":
				gp.ui.gameFinished = true;
				gp.stopMusic();
				gp.playSE(4);
				gp.ui.showMessage("You Win!");
				
			}
		}
		
	}
	
	public void draw(Graphics2D g2) { // method to draw each sprite in particular frame
		
		BufferedImage image = null; // which sprite being used currently set to null
		
		switch(direction) {
		case "up":
			if(spriteNum == 1) {
				image = up1;
			}
			if(spriteNum == 2) {
				image = up2;
			}
			break;
		case "down":
			if(spriteNum == 1) {
				image = down1;
			}
			if(spriteNum == 2) {
				image = down2;
			}
			break;
		case "left":
			if(spriteNum == 1) {
				image = left1;
			}
			if(spriteNum == 2) {
				image = left2;
			}
			break;
		case "right":
			if(spriteNum == 1) {
				image = right1;
			}
			if(spriteNum == 2) {
				image = right2;
			}
			break;
		}
		g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null); // drawing character in centre of screen
		
	}
}






