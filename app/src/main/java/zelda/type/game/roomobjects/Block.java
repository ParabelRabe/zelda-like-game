package zelda.type.game.roomobjects;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.enums.Direction;

public class Block {
    
    BufferedImage image;
    Rectangle zone;
    int x;
    int y;
    boolean movable;
    Direction direction;
    int widerstand;

    public Block(BufferedImage image){
        this(image, new Rectangle());
    }

    public Block(BufferedImage image, Rectangle zone){
        this(image, zone, false, Direction.UP);
    }

    public Block(BufferedImage image, Rectangle zone, boolean movable, Direction direction){
        this.image = image;
        this.zone = zone;
        this.x = 0;
        this.y = 0;
        this.movable = movable;
        this.direction = direction;
        widerstand = 20;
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

    public Block copyMe(){
        Block n = new Block(image);
        n.getZone().x = zone.x;
        n.getZone().y = zone.y;
        n.getZone().width = zone.width;
        n.getZone().height = zone.height;
        n.setDirection(direction);
        n.setMovable(movable);
        return n;
    }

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

    public boolean isMovable() {
        return movable;
    }

    public void setMovable(boolean movable) {
        this.movable = movable;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getWiderstand() {
        return widerstand;
    }

    public void setWiderstand(int widerstand) {
        this.widerstand = widerstand;
    }

    
    
}
