/*********************************************************************************
*File: Cannon.java
*Author: Onur Ozuduru
*   e-mail: onur.ozuduru { at } gmail.com
*   github: github.com/onurozuduru
*   twitter: twitter.com/OnurOzuduru
*
*License: The MIT License (MIT)
*
*   Copyright (c) 2014 Onur Ozuduru
*   Permission is hereby granted, free of charge, to any person obtaining a copy
*   of this software and associated documentation files (the "Software"), to deal
*   in the Software without restriction, including without limitation the rights
*   to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
*   copies of the Software, and to permit persons to whom the Software is
*   furnished to do so, subject to the following conditions:
*  
*   The above copyright notice and this permission notice shall be included in all
*   copies or substantial portions of the Software.
*  
*   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
*   IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
*   FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
*   AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
*   LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
*   OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
*   SOFTWARE.
*********************************************************************************/

package com.ozuduru.shooterGame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JPanel;

public class Cannon extends JPanel {
	private final String filePathCannonImage = "images/cannons/cannon0.png",
			filePathCannonFireImage = "images/cannons/cannon1.png",
			filePathBackGround = "images/backgrounds/cannonbg.png";
	
	private PanelSize panelSize;
	
	private Image cannonImage, cannonFireImage;
	
	private int windowPanelPosY, imagePosY;
	private double imageAngle;
	private static boolean isFire;
	
	public Cannon() {
		panelSize.setWidth(100);
		panelSize.setHeight(150);
		windowPanelPosY = calculateWindowPanelPostY();

		initializeElements();
	}

	private void initializeElements() {
		initializeSizeAndPosition();
		setBackground(Color.WHITE);
		setIsFire(false);
		setImages();
	}

	private int calculateWindowPanelPostY() {
		return (Game.HEIGHT / 2) - (panelSize.getHeight() / 2) + 50;
	}

	private void initializeSizeAndPosition() {
		setBounds(0, windowPanelPosY, panelSize.getWidth(), panelSize.getHeight());
	}

	private void setImages() {
		initializeNormalFiredCanonImages();
		
		checkingCannonImageHeight();
		
		imagePosY = calculateCannonImagePosY();
		imageAngle = 0;
	}

	private void initializeNormalFiredCanonImages() {
		cannonImage = Toolkit.getDefaultToolkit().getImage(getClass().getResource(filePathCannonImage));
		cannonFireImage = Toolkit.getDefaultToolkit().getImage(getClass().getResource(filePathCannonFireImage));
	}

	private void checkingCannonImageHeight() {
		while(cannonImage.getHeight(null) == -1)
		System.out.println("class Canon: Waiting for image height...");
	}

	private int calculateCannonImagePosY() {
		return (panelSize.getHeight() / 2) - (cannonImage.getHeight(null) / 2) - 15;
	}

	public static void setIsFire(boolean f) {
		isFire = f;
	}
	
	public void rotate(int x, int y, boolean fire) {
		setIsFire(fire);
		imageAngle = calculateAngleImageAccordingToXY(x, y);
		repaint();
	}

	public double calculateAngleImageAccordingToXY(int x, int y) {
		return Math.atan2(y - (windowPanelPosY + imagePosY), x);
	}
	
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		Graphics2D g2d = (Graphics2D) g;
		
		int rotationOriginY = imagePosY + 60;
		int rotationOriginX = 15;
		g2d.rotate(imageAngle, rotationOriginX, rotationOriginY);
		
		paintFire(g2d);
	}

	public void paintFire(Graphics g2d) {
		if(!isFire) 	
			g2d.drawImage(cannonImage, 0, imagePosY, null);
		else
			g2d.drawImage(cannonFireImage, 0, imagePosY, null);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		drawBackgroundPanel(g);
	}

	public void drawBackgroundPanel(Graphics g) {
		g.drawImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource(filePathBackGround)), 0, 0, null);
	}
}
