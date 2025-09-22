package com.ozuduru.shooterGame;

public class MoveSpeed {
	private int moveSpeed;

	public int getMoveSpeed() {
		return moveSpeed;
	}

	public void setMoveSpeed(int moveSpeed) {
		if (moveSpeed >= 0)
			this.moveSpeed = moveSpeed;
		else
			throw new IllegalArgumentException("moveSpeed CANNOT BE negative!");
	}
}
