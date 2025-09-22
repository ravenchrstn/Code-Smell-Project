package com.ozuduru.shooterGame;
import javax.swing.JPanel;
import java.awt.Dimension;

public class PanelSize extends JPanel {
	private int width, height;

	public PanelSize(int width, int height) {
		this.width = width;
		this.height = height;
	}

	public void setSizePositionPanel(Coordinate coordinates) {
		setPreferredSize(new Dimension(this.width, this.height));
		setBounds(coordinates.getX(), coordinates.getY(), this.width, this.height);
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}
	
}
