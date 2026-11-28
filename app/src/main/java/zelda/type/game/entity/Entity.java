package zelda.type.game.entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.enums.Direction;

public class Entity {
    
    int x, y;
    double speed;

    BufferedImage up1, up2, left1, left2, right1, right2, down1, down2;
    BufferedImage up1d, up2d, left1d, left2d, right1d, right2d, down1d, down2d;
    Direction direction;
    int spriteCounter = 0;
    int spriteNumber = 1;
    int spriteNumberMax = 2;
    Rectangle zone;
    boolean collisionOn = false;
    boolean hasBummerang = false;
    
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    public double getSpeed() {
        return speed;
    }
    public void setSpeed(double speed) {
        this.speed = speed;
    }
    public BufferedImage getUp1() {
        return up1;
    }
    public void setUp1(BufferedImage up1) {
        this.up1 = up1;
    }
    public BufferedImage getUp2() {
        return up2;
    }
    public void setUp2(BufferedImage up2) {
        this.up2 = up2;
    }
    public BufferedImage getLeft1() {
        return left1;
    }
    public void setLeft1(BufferedImage left1) {
        this.left1 = left1;
    }
    public BufferedImage getLeft2() {
        return left2;
    }
    public void setLeft2(BufferedImage left2) {
        this.left2 = left2;
    }
    public BufferedImage getRight1() {
        return right1;
    }
    public void setRight1(BufferedImage right1) {
        this.right1 = right1;
    }
    public BufferedImage getRight2() {
        return right2;
    }
    public void setRight2(BufferedImage right2) {
        this.right2 = right2;
    }
    public BufferedImage getDown1() {
        return down1;
    }
    public void setDown1(BufferedImage down1) {
        this.down1 = down1;
    }
    public BufferedImage getDown2() {
        return down2;
    }
    public void setDown2(BufferedImage down2) {
        this.down2 = down2;
    }
    public Direction getDirection() {
        return direction;
    }
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    public int getSpriteCounter() {
        return spriteCounter;
    }
    public void setSpriteCounter(int spriteCounter) {
        this.spriteCounter = spriteCounter;
    }
    public int getSpriteNumber() {
        return spriteNumber;
    }
    public void setSpriteNumber(int spriteNumber) {
        this.spriteNumber = spriteNumber;
    }
    public int getSpriteNumberMax() {
        return spriteNumberMax;
    }
    public void setSpriteNumberMax(int spriteNumberMax) {
        this.spriteNumberMax = spriteNumberMax;
    }
    public Rectangle getZone() {
        return zone;
    }
    public void setZone(Rectangle zone) {
        this.zone = zone;
    }
    public boolean isCollisionOn() {
        return collisionOn;
    }
    public void setCollisionOn(boolean collisionOn) {
        this.collisionOn = collisionOn;
    }
    public BufferedImage getUp1d() {
        return up1d;
    }
    public void setUp1d(BufferedImage up1d) {
        this.up1d = up1d;
    }
    public BufferedImage getUp2d() {
        return up2d;
    }
    public void setUp2d(BufferedImage up2d) {
        this.up2d = up2d;
    }
    public BufferedImage getLeft1d() {
        return left1d;
    }
    public void setLeft1d(BufferedImage left1d) {
        this.left1d = left1d;
    }
    public BufferedImage getLeft2d() {
        return left2d;
    }
    public void setLeft2d(BufferedImage left2d) {
        this.left2d = left2d;
    }
    public BufferedImage getRight1d() {
        return right1d;
    }
    public void setRight1d(BufferedImage right1d) {
        this.right1d = right1d;
    }
    public BufferedImage getRight2d() {
        return right2d;
    }
    public void setRight2d(BufferedImage right2d) {
        this.right2d = right2d;
    }
    public BufferedImage getDown1d() {
        return down1d;
    }
    public void setDown1d(BufferedImage down1d) {
        this.down1d = down1d;
    }
    public BufferedImage getDown2d() {
        return down2d;
    }
    public void setDown2d(BufferedImage down2d) {
        this.down2d = down2d;
    }
    public boolean isHasBummerang() {
        return hasBummerang;
    }
    public void setHasBummerang(boolean hasBummerang) {
        this.hasBummerang = hasBummerang;
    }

    
}
