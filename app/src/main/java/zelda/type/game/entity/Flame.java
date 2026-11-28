package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import zelda.type.game.GamePanel;
import zelda.type.game.tiles.MapReader;

public class Flame{

    GamePanel gamepanel;
    int x, y;
    Rectangle zone;
    BufferedImage image;
    ArrayList<BufferedImage> images;
    int i;
    int damage;
    int dauer;
    public Flame(int x, int y, GamePanel gamepanel, MapReader mr){
        this.x = x + (int)(0.5*gamepanel.getRealTileSize());
        this.y = y;
        zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
        this.gamepanel = gamepanel;
        setDefault(mr);
    }

    public void setDefault(MapReader mr){
        images = new ArrayList<>();
        images.add(mr.getImage("flame1"));
        images.add(mr.getImage("flame2"));
        i = 0;
        image = images.get(0);
        zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
        damage = 1;
        dauer = 0;
    }

    public void update() {
        dauer++;
        if(dauer == 4){
            dauer = 0;
            i = (i+1)%2;
            image = images.get(i);
        }
    }

    public void draw(Graphics2D g2) {
        g2.drawImage(image, x, y, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
        g2.setColor(new Color(255, 0, 0));
        if(gamepanel.isZoneanzeigen()) g2.fillRect(x + (int)zone.getX(), y + (int)zone.getY(), (int)zone.getWidth(), (int)zone.getHeight());
        g2.setColor(new Color(50, 50, 50));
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

    public Rectangle getZone() {
        return zone;
    }

    public void setZone(Rectangle zone) {
        this.zone = zone;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public ArrayList<BufferedImage> getImages() {
        return images;
    }

    public void setImages(ArrayList<BufferedImage> images) {
        this.images = images;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    
    
}
