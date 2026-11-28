package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.entity.Player;

public abstract class Collectible {
    BufferedImage image;
    int x;
    int y;
    int value;
    Rectangle zone;

    public Collectible(BufferedImage image, Rectangle zone, int x, int y, int value){
        this.image = image;
        this.x = x;
        this.y = y;
        this.value = value;
        this.zone = zone;
    }

    public abstract void addValue(Player p);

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

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public Rectangle getZone() {
        return zone;
    }

    public void setZone(Rectangle zone) {
        this.zone = zone;
    }

    
}
