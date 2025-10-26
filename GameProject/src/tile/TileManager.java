package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import Main.GamePanel;

public class TileManager {
	
	GamePanel gp;
	public Tile[] tile;
	public int mapTileNum[][]; // finding tile number in text file
	
	public TileManager(GamePanel gp) {
		this.gp = gp;
		
		tile = new Tile[10]; // number of tile types
		mapTileNum = new int[gp.maxWorldCol][gp.maxWorldRow]; // setting row and col to that of game panel size
		
		getTileImage();
		loadMap("/maps/world01.txt");
	}
	
	public void getTileImage() {
		
		try {
			
			// the following use the image variable from Tile.java to get store the tile images
			
			// grass - 0
			tile[0] = new Tile();
			tile[0].image = ImageIO.read(getClass().getResourceAsStream("/tiles/grass1.png"));
			
			// wall - 1
			tile[1] = new Tile();
			tile[1].image = ImageIO.read(getClass().getResourceAsStream("/tiles/WallMoss.png"));
			tile[1].collision = true; // wall cant be walked through
			
			
			// water - 2
			tile[2] = new Tile();
			tile[2].image = ImageIO.read(getClass().getResourceAsStream("/tiles/water1.png"));
			tile[2].collision = true;
			
			
			// dirt - 3
			tile[3] = new Tile();
			tile[3].image = ImageIO.read(getClass().getResourceAsStream("/tiles/dirt1.png"));
			
			
			// tree - 4
			tile[4] = new Tile();
			tile[4].image = ImageIO.read(getClass().getResourceAsStream("/tiles/tree1.png"));
			tile[4].collision = true;
			
			
			// sand - 5
			tile[5] = new Tile();
			tile[5].image = ImageIO.read(getClass().getResourceAsStream("/tiles/sand1.png"));
			
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
	public void loadMap(String filePath) {
		try {
			
			InputStream is = getClass().getResourceAsStream(filePath); // input text file
			BufferedReader br = new BufferedReader(new InputStreamReader(is)); //  reads text file
			
			int col = 0;
			int row = 0;
			
			while(col < gp.maxWorldCol && row < gp.maxWorldRow) { // max rown and col are the limit
				String line = br.readLine(); // reads single line from map file and puts it in String line
				
				while(col < gp.maxWorldCol) {
					String numbers[] = line.split(" "); // adds all things aprt from specified "" 
					// puts all numebrs in first line into numbers array
					
					int num = Integer.parseInt(numbers[col]); // convert back after using split function
					
					mapTileNum[col][row] = num; // inserting values into final array
					col++;
				}
				if(col == gp.maxWorldCol) { // reset col when you reach end
					col = 0;
					row++;
				}
			}
			br.close();
			
		} catch(Exception e) {
			
		}
	}
	
	public void draw(Graphics2D g2) {
		
		int worldCol = 0;
		int worldRow = 0;
		
		while(worldCol < gp.maxWorldCol && worldRow < gp.maxWorldRow) { // so we dont add tiles off screen
			
			int tileNum = mapTileNum[worldCol][worldRow]; // gets current tile
			
			// world cooredinates
			int worldX = worldCol * gp.tileSize;
			int worldY = worldRow * gp.tileSize;
			
			// screen coordinates
			// adding gp.player.screen prevents players from going to corner and showing black tiles
			int screenX = worldX - gp.player.worldX + gp.player.screenX;
			int screenY = worldY - gp.player.worldY + gp.player.screenY;
			
			// if statment to only draw necessary tiles (improves rendering for bigger maps)	
			if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
					worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
					worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
					worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
				g2.drawImage(tile[tileNum].image, screenX, screenY, gp.tileSize, gp.tileSize, null);
			}
			worldCol++;
			
			if(worldCol == gp.maxWorldCol) { // reset when you reach end of first col
				worldCol = 0;
				worldRow ++;
			}
		}
	}
	
}





