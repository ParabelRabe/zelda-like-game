package zelda.type.game.items;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import zelda.type.game.GamePanel;

public class FireBall {
    int x, y;
    Rectangle zone;
    BufferedImage image;
    GamePanel gamepanel;
    int damage;
    boolean exploded;
    ArrayList<BufferedImage> images;
    int timer = 1000;
    double ndeltaX;
    double ndeltaY;
    int picture;
    int speed;
    
    public FireBall(int x, int y, double ndeltaX, double ndeltaY, GamePanel gamepanel){
        this.x = x;
        this.y = y;
        this.ndeltaX = ndeltaX;
        this.ndeltaY = ndeltaY;
        this.gamepanel = gamepanel;
        exploded = false;
        zone = new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0 + gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()*1/2);
        images = new ArrayList<>();
        images.add(gamepanel.getTilemanager().getMr().getImage("FireBall1"));
        images.add(gamepanel.getTilemanager().getMr().getImage("FireBall2"));
        images.add(gamepanel.getTilemanager().getMr().getImage("FireBall3"));
        images.add(gamepanel.getTilemanager().getMr().getImage("FireBall4"));
        picture = 0;
        image = images.get(picture);
        damage = 2;
        speed = 5;
    }

    public void update(){
        if(timer%3 == 0){
            picture = (picture+1)%4;
        }
        image = images.get(picture);
        setX(getX() + (int)(ndeltaX*speed));
        setY(getY() + (int)(ndeltaY*speed));
        boolean treffer = gamepanel.getCollisionchecker().checkFireBall(this);
        if(timer == 0 || treffer){
            exploded = true;
        }
        timer--;
    }

    public void draw(Graphics2D g2){
        g2.drawImage(image, x, y, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
        g2.setColor(new Color(255, 255, 0));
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

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public boolean isExploded() {
        return exploded;
    }

    public void setExploded(boolean exploded) {
        this.exploded = exploded;
    }


    
}

