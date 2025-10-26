package Main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {
	
	Clip clip; // used to topen audio files
	URL soundURL[] = new URL[30]; // stores file path of all sound files (we choose 30)
	
	// contructor
	public Sound() {
		
		soundURL[0] = getClass().getResource("/sound/BlueBoyAdventure.wav");
		soundURL[1] = getClass().getResource("/sound/coin.wav");
		soundURL[2] = getClass().getResource("/sound/powerup.wav");
		soundURL[3] = getClass().getResource("/sound/unlock.wav");
		soundURL[4] = getClass().getResource("/sound/fanfare.wav");
	}
	
	public void setFile(int i) {
		
		try {
			
			// format to open audio files in java
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]); // get index from input
			clip = AudioSystem.getClip();
			clip.open(ais);
		} catch (Exception e) {
		}
	}
	
	public void play() {
		
		clip.start();
	}
	
	public void loop() {
		
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	
	public void stop() {
		
		clip.stop();
	}

}






