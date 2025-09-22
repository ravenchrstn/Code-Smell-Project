package com.ozuduru.shooterGame;

public class GameOverBoundary {
    private int gameOverBoundary;

    public void initializeGameOverBoundary() {
        this.gameOverBoundary = 100;
    }

    public boolean isBeforeGameOverBoundary(int x) {
        return x > this.gameOverBoundary;
    }

    public int getGameOverBoundary() {
        return gameOverBoundary;
    }

    public void setGameOverBoundary(int gameOverBoundary) {
        this.gameOverBoundary = gameOverBoundary;
    }
}
