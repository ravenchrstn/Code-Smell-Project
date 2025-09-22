package com.ozuduru.shooterGame;

import java.awt.Cursor;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;

public class Cursors {
    protected static Cursor CURSOR_LOCKED, CURSOR_UNLOCKED, CURSOR_DEFAULT;
    private Toolkit toolkit = Toolkit.getDefaultToolkit();
    private final String filePathCursorLocked = "images/cursors/locked.png",
                        filePathCursorUnlocked = "images/cursors/unlocked.png",
                        filePathCursorDefault = "images/cursors/default.png";
    private Image lockedImage, unlockedImage, menuImage;
    private Cursor cursorLocked, cursorDefault, cursorUnlocked;

    public void initCursors() {
        readImageFromFilePaths();
        createNewCursors();
    }

    public void readImageFromFilePaths() {
        this.lockedImage = toolkit.getImage(getClass().getResource(filePathCursorLocked));
		this.unlockedImage = toolkit.getImage(getClass().getResource(filePathCursorUnlocked));
		this.menuImage = toolkit.getImage(getClass().getResource(filePathCursorDefault));
    }

    public void createNewCursors() {
        cursorLocked = toolkit.createCustomCursor(lockedImage, new Point(20, 20), "cursorLocked");
		cursorUnlocked = toolkit.createCustomCursor(unlockedImage, new Point(20, 20), "cursorUnlocked");
		cursorDefault = toolkit.createCustomCursor(menuImage, new Point(16, 16), "cursorDefault");
    }

    public Cursor getCursorLocked() {
        return cursorLocked;
    }

    public void setCursorLocked(Cursor cursorLocked) {
        this.cursorLocked = cursorLocked;
    }

    public Cursor getCursorDefault() {
        return cursorDefault;
    }

    public void setCursorDefault(Cursor cursorDefault) {
        this.cursorDefault = cursorDefault;
    }

    public Cursor getCursorUnlocked() {
        return cursorUnlocked;
    }

    public void setCursorUnlocked(Cursor cursorUnlocked) {
        this.cursorUnlocked = cursorUnlocked;
    }

    public Image getLockedImage() {
        return lockedImage;
    }

    public void setLockedImage(Image lockedImage) {
        this.lockedImage = lockedImage;
    }

    public Image getUnlockedImage() {
        return unlockedImage;
    }

    public void setUnlockedImage(Image unlockedImage) {
        this.unlockedImage = unlockedImage;
    }

    public Image getMenuImage() {
        return menuImage;
    }

    public void setMenuImage(Image menuImage) {
        this.menuImage = menuImage;
    }
}
