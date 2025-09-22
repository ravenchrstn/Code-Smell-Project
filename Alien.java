/*********************************************************************************
*File: Alien.java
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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.swing.JPanel;
import javax.swing.Timer;

public abstract class Alien extends JPanel implements Creature, MouseListener {
	private final int scorePoint = 100;
	
	protected GameOverBoundary gameOverBoundary;
	protected Coordinate coordinate;
	protected PanelSize panelSize;
	protected MoveSpeed moveSpeed;	
	protected boolean isDead;
	
	protected Frames frames;
	protected Timer animationTimer;

	public abstract void shooting();
	
	public Alien(BufferedImage[] bufferedImageList, int frameLivingLimit, Coordinate coordinates) {
		initializeSprite(bufferedImageList, coordinates, frameLivingLimit);
		initializeInitialValue(bufferedImageList);
		panelSize.setSizePositionPanel(coordinates);
		setTransparentBackground();
		addListener();
		animationLoop();
	}
	
	public Alien(SpriteSheetConfig ssc, int frameLivingLimit, Coordinate coordinates) 
			throws IOException {
		this(SpriteSheetLoader.createSprites(ssc), frameLivingLimit, coordinates);
	}
	
	public void initializeSprite(BufferedImage[] bufferedImageList, Coordinate coordinates, int frameLivingLimit) {
		frames.setAllFrames(bufferedImageList, frameLivingLimit);
		coordinate.setX(coordinates.getX());
		coordinate.setY(coordinates.getY());
	}
	
	public void initializeInitialValue(BufferedImage[] bufferedImageList) {
		panelSize.setWidth(bufferedImageList[0].getWidth());
		panelSize.setHeight(bufferedImageList[0].getHeight());
		isDead = false;
		gameOverBoundary.initializeGameOverBoundary();
	}
	
	public void setTransparentBackground() {
		setOpaque(true);
		setBackground(new Color(0, 0, 0, 0));
	}

	public void addListener() {
		addMouseListener(this);
	}
	
	public void animationLoop() {
		animationTimer = new Timer(Game.REFRESH_TIME, new ActionListener() {		
			@Override
			public void actionPerformed(ActionEvent e) {
				if(!GameBoard.isGameOver)
					updateFrame();
			}});
		animationTimer.start();
	}
	
	@Override
	public Timer getAnimationTimer() {
		return animationTimer;
	}
	
	@Override
	public void move() {
		if(!isDead){
			if(gameOverBoundary.isBeforeGameOverBoundary(coordinate.getX()))
				coordinate.substractionX(moveSpeed.getMoveSpeed());
			else {
				gameOver();
			}
			setLocation(coordinate.getX(), coordinate.getY()); 
		}
	}
	
	public void gameOver() {
		coordinate.setX(gameOverBoundary.getGameOverBoundary());
		GameBoard.isGameOver = true;
		animationTimer.stop();
	}

	@Override
	public boolean isAlive() {
		return frames.isAlive();
	}
	
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		Graphics2D g2d = (Graphics2D) g;
		
		if(isAlive())
			drawCurrentImage(g2d);
		else
			drawTransparentColor();
	}
	
	public void drawCurrentImage(Graphics2D g2d) {
		g2d.drawImage(frames.getFrames()[frames.getFrameCurrent()], 0, 0, null);
	}
	
	public void drawTransparentColor() {
		setForeground(new Color(0,0,0,0));
	}
	
	@Override
	public void updateFrame() {
		setNewLocationOfPanel();
		frames.decideCurrentFrame(isDead);
		paintCurrentImage();
	}

	public void setNewLocationOfPanel() {
		move();
	}
	
	public void paintCurrentImage() {
		repaint();
	}

	@Override
	public int getScorePoint() {
		return this.scorePoint;
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		if(GameBoard.isGameOver)
			return;
		Cannon.setIsFire(true);
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		setCursor(Game.cursor.getCursorLocked());
	}

	@Override
	public void mouseExited(MouseEvent e) {
		setCursor(Game.cursor.getCursorUnlocked());
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if(GameBoard.isGameOver)
			return;
		Cannon.setIsFire(true);
		shooting();
		updateFrame();
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		if(GameBoard.isGameOver)
			return;
		Cannon.setIsFire(false);
	}

}
