package com.ozuduru.shooterGame;

public class SpriteSheetConfig {
	private String filePath;
	private int row, col;

	public SpriteSheetConfig(String filePath, int row, int col) {
		this.filePath = filePath;
		this.row = row;
		this.col = col;
	}
	
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public int getRow() {
		return row;
	}
	public void setRow(int row) {
		this.row = row;
	}
	public int getCol() {
		return col;
	}
	public void setCol(int col) {
		this.col = col;
	}
}
