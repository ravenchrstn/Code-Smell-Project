package com.ozuduru.shooterGame;
import java.awt.image.BufferedImage;

public class Frames {
	private BufferedImage[] bufferedImageList;
	private int frameLivingLimit, frameDeadLimit, frameCurrent, frameStart;

	public void setAllFrames(BufferedImage[] bufferedImageList, int frameLivingLimit) {
		this.bufferedImageList = bufferedImageList;
		if(frameLivingLimit > 0)
			this.frameLivingLimit = frameLivingLimit;
		else
			throw new IllegalArgumentException("frameLivingLimit CANNOT BE zero or a negative number!");
		this.frameDeadLimit = bufferedImageList.length;
		this.frameStart = 0;
		this.frameCurrent = frameStart;
	}

	public boolean isAlive() {
		return (this.getFrameCurrent() < this.getFrameDeadLimit());
	}

	public void decideCurrentFrame(boolean isDead) {
		if ((++frameCurrent == frameLivingLimit) && !isDead)
			this.setFrameStart(frameStart);
		else if (isDead) {
			frameCurrent = (frameCurrent < frameLivingLimit) ? frameLivingLimit : (frameCurrent + 1);
			this.setFrameCurrent(frameCurrent);
		}
	}
	
	public BufferedImage[] getFrames() {
		return bufferedImageList;
	}

	public void setFrames(BufferedImage[] bufferedImageList) {
		this.bufferedImageList = bufferedImageList;
	}

	public int getFrameLivingLimit() {
		return frameLivingLimit;
	}

	public void setFrameLivingLimit(int frameLivingLimit) {
		this.frameLivingLimit = frameLivingLimit;
	}

	public int getFrameDeadLimit() {
		return frameDeadLimit;
	}

	public void setFrameDeadLimit(int frameDeadLimit) {
		this.frameDeadLimit = frameDeadLimit;
	}

	public int getFrameCurrent() {
		return frameCurrent;
	}

	public void setFrameCurrent(int frameCurrent) {
		this.frameCurrent = frameCurrent;
	}
	
	public int incrementAndGetFrameCurrent() {
		return ++this.frameCurrent;
	}

	public int getFrameStart() {
		return frameStart;
	}

	public void setFrameStart(int frameStart) {
		this.frameStart = frameStart;
	}
}
