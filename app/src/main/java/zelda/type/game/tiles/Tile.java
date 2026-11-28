package zelda.type.game.tiles;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.enums.Collision;

public class Tile {
    
    BufferedImage image;
    Collision collision = Collision.WALL;
    Rectangle zone;
    int x;
    int y;

    public Tile(BufferedImage image){
        this(image, new Rectangle());
    }

    public Tile(BufferedImage image, Rectangle zone){
        this(image, zone, Collision.NONE);
    }

    public Tile(BufferedImage image, Rectangle zone, Collision collision){
        this.image = image;
        this.zone = zone;
        this.collision = collision;
        this.x = 0;
        this.y = 0;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public Collision getCollision() {
        return collision;
    }

    public void setCollision(Collision collision) {
        this.collision = collision;
    }

    public Rectangle getZone() {
        return zone;
    }

    public void setZone(Rectangle zone) {
        this.zone = zone;
    }

    public Tile copyMe(){
        Tile n = new Tile(image);
        n.getZone().x = zone.x;
        n.getZone().y = zone.y;
        n.getZone().width = zone.width;
        n.getZone().height = zone.height;
        n.setCollision(collision);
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

    
    
}
