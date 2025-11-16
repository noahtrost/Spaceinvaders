package trost.noah.application;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

@SuppressWarnings("serial")
public class SpaceInvaders extends JPanel implements ActionListener, KeyListener {
		
	
	//board
	int tileSize = 32;
	int rows = 16;
	int columns = 16;
	int boardWidth = tileSize * columns;
	int boardHeight = tileSize * rows;
	
	Image shipImg;
	Image alienImg;
	Image alienCyanImg;
	Image alienMagentaImg;
	Image alienYellowImg;
	
	List<Image> alienImages;
	
	Timer gameLoop;
	
	//ship
	int shipWidth = tileSize*2;
	int shipHeight = tileSize*3;
	int shipX = boardWidth/2 - tileSize;
	int shipY = boardHeight - tileSize*4;
	int shipVelocityX = tileSize;
	Block ship;
	
	//alien
	int alienWidth = tileSize;
	int alienHeight = tileSize;
	int alienX = boardWidth/2;
	int alienY = tileSize*3;
	Block alien;	
	Block alienCyan;

	
	//Constructor
	public SpaceInvaders() {
		this.setPreferredSize(new Dimension(boardWidth, boardHeight));
		this.setBackground(Color.black);
		this.setFocusable(true);
		addKeyListener(this);
		
		
		
		//load Images
		shipImg = new ImageIcon(getClass().getResource("images/gojo.png")).getImage();
		alienImg = new ImageIcon(getClass().getResource("images/alien.png")).getImage();
		alienCyanImg = new ImageIcon(getClass().getResource("images/alien-cyan.png")).getImage();
		alienMagentaImg = new ImageIcon(getClass().getResource("images/alien-magenta.png")).getImage();
		alienYellowImg = new ImageIcon(getClass().getResource("images/alien-yellow.png")).getImage();

		alienImages = new ArrayList<>();
		alienImages.add(alienImg);
		alienImages.add(alienCyanImg);
		alienImages.add(alienMagentaImg);
		alienImages.add(alienYellowImg);
		
		ship = new Block(shipX, shipY, shipWidth, shipHeight, shipImg);
		alien = new Block(alienX, alienY, alienWidth, alienHeight, alienImg);
		alienCyan = new Block(alienX-tileSize, alienY, alienWidth, alienHeight, alienCyanImg);
	
		gameLoop = new Timer(1000/60, this);
		gameLoop.start();
	}
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	
	public void draw(Graphics g) {
		g.drawImage(ship.getImg(), ship.getX(), ship.getY(), ship.getWidth(), ship.getHeight(), null);
		g.drawImage(alien.getImg(), alien.getX(), alien.getY(), alien.getWidth(), alien.getHeight(), null);
		g.drawImage(alienCyan.getImg(), alienCyan.getX(), alienCyan.getY(), alienCyan.getWidth(), alienCyan.getHeight(), null);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		repaint();
	}

	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_LEFT && ship.getX() > 0) {
			ship.setX(ship.getX() - shipVelocityX);
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_LEFT && ship.getX() > 0) {
			ship.setX(ship.getX() - shipVelocityX);
		}
		else if (e.getKeyCode() == KeyEvent.VK_RIGHT && ship.getX() < boardWidth - 2*tileSize) {
			ship.setX(ship.getX() + shipVelocityX);
		}
	}
}
