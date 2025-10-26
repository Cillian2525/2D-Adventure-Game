package Main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.text.DecimalFormat;

import object.OBJ_Key;

public class UI {
	
	GamePanel gp;
	Font arial_40, arial_80B; // font variable and size
	BufferedImage keyImage;  // variable to store image of the key
	public boolean messageOn = false; // show string while true
	public String message = ""; // message to be displayed
	int messageCounter = 0;
	public boolean gameFinished = false; // ends game when true
	
	double playTime;
	DecimalFormat dFormat = new DecimalFormat("#0.00"); // used to round timer to 2 decimals
	
	public UI(GamePanel gp) {
		this.gp = gp;
		
		arial_40 = new Font("Ariel", Font.PLAIN, 40); // instantiating font class
		arial_80B = new Font("Ariel", Font.BOLD, 80); 
		OBJ_Key key = new OBJ_Key(); // instatiating image of key
		keyImage = key.image;
	}
	
	public void showMessage(String text) { // for showing text on screen as a notification (for now anyway)
		
		message = text;
		messageOn = true;
	}
	
	public void draw(Graphics2D g2) {
		
		if(gameFinished == true) { // end game if true
			
			String text;
			int textLength; 
			int x;
			int y;
			
			// first text
			g2.setFont(arial_40);
			g2.setColor(Color.white);
			text = "You found the treasure!";
			textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth(); // finds length of text in pixels ig
			x = gp.screenWidth/2 - textLength/2;
			y = gp.screenHeight/2 - (gp.tileSize*3); // to have text not blocking character
			g2.drawString(text, x, y);
			
			// Second text
			text = "Your time is: "+dFormat.format(playTime);
			textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth(); // finds length of text in pixels ig
			x = gp.screenWidth/2 - textLength/2;
			y = gp.screenHeight/2 + (gp.tileSize*5); // to have text not blocking character
			g2.drawString(text, x, y);
			
			// third text
			g2.setFont(arial_80B);
			g2.setColor(Color.yellow);
			text = "Congratulations!";
			textLength = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth(); // finds length of text in pixels ig
			x = gp.screenWidth/2 - textLength/2;
			y = gp.screenHeight/2 + (gp.tileSize*2); // to have text not blocking character
			g2.drawString(text, x, y);

			
			
			gp.gameThread = null;
		}
		else { // continue otherwise
			
			g2.setFont(arial_40); // font
			g2.setColor(Color.white); // color
			g2.drawImage(keyImage, gp.tileSize/2, gp.tileSize/2, gp.tileSize, gp.tileSize, null); // drawing keyImage on screen
			g2.drawString("x "+gp.player.hasKey, 80, 60); // where to print out number of keys on screen. y value works different here
			
			// TIME
			playTime +=(double)1/60; // calculating time
			g2.drawString("Time: "+dFormat.format(playTime), gp.tileSize*11, 60); // setting where timer goes
			
			// MESSAGE
			if(messageOn == true) {
				
				g2.setFont(g2.getFont().deriveFont(30F));
				g2.drawString(message, gp.tileSize/2, gp.tileSize*5); // setting where message is displayed
				
				messageCounter++;
				if(messageCounter > 90) { // used to make text dissapear after 1.5 seconds
					messageCounter = 0;
					messageOn = false;
				}
				
			}
			
		}
		
	}

}
