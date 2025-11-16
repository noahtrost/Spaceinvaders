package trost.noah.application;

import java.awt.Image;

public class Block {
	private int x;
	private int y;
	private int width;
	private int height;
	private Image img;
	private boolean alive = true;
	private boolean used = false;
	
	Block(int x, int y , int width, int height, Image image){
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.img = image;
		
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public Image getImg() {
		return img;
	}

	public boolean isAlive() {
		return alive;
	}

	public boolean isUsed() {
		return used;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public void setImg(Image img) {
		this.img = img;
	}

	public void setAlive(boolean alive) {
		this.alive = alive;
	}

	public void setUsed(boolean used) {
		this.used = used;
	}
	
}