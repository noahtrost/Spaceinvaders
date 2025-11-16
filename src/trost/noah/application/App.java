package trost.noah.application;

import javax.swing.JFrame;

public class App {

	public static void main(String[] args) {
		//window variables
		int tileSize = 32; // in pixel
		int columns = 16;
		int rows = 16;
		
		int boardWidth= columns * tileSize;	// 512px
		int boardHeight = rows * tileSize; // 512px
		
		JFrame frame = new JFrame("Space Invaders"); //Creates Frame called SpaceInvaders
		frame.setSize(boardWidth, boardHeight);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		SpaceInvaders spaceInvaders = new SpaceInvaders();
		frame.add(spaceInvaders);
		frame.pack();
		spaceInvaders.requestFocus();
		frame.setVisible(true);
		
		

	}

}
