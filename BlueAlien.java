/*********************************************************************************
*File: BlueAlien.java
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

import java.awt.image.BufferedImage;
import java.io.IOException;

public class BlueAlien extends Alien {
	private final int scorePoint = 200;
	
	protected int strengthAfterShot, shotCount;
	private int secondFrameLivingLimit;
	
	public BlueAlien(BufferedImage[] bufferedImageList, int frameLivingLimit, Coordinate coordinates) {
		super(bufferedImageList, frameLivingLimit / 2, coordinates);
		moveSpeed.setMoveSpeed(6);
		secondFrameLivingLimit = frameLivingLimit;

		shotCount = 0;
		setStrengthAfterShot(3);
	}
	
	public BlueAlien(SpriteSheetConfig ssc, int frameLivingLimit, Coordinate coordinates) throws IOException {
		this(SpriteSheetLoader.createSprites(ssc), frameLivingLimit, coordinates);
	}
	
	public void setStrengthAfterShot(int strength) {
		if(strength >= 0)
			this.strengthAfterShot = strength;
		else
			throw new IllegalArgumentException("Value of strength CANNOT BE a negative number!");
	}

	@Override
	public void shooting() {
		int frameNumberAfterShot = 6;
		if (++shotCount < strengthAfterShot) {
			frames.setFrameStart(frameNumberAfterShot);
			frames.setFrameLivingLimit(secondFrameLivingLimit);
		}
		else
			isDead = true;
		repaint();
	}

	@Override
	public int getScorePoint() {
		return this.scorePoint;
	}
}
