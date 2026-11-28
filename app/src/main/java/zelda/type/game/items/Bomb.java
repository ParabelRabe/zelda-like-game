package zelda.type.game.items;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import zelda.type.game.GamePanel;

public class Bomb {
    int x, y;
    Rectangle zone;
    BufferedImage image;
    GamePanel gamepanel;
    int timer;
    int damage;
    boolean exploded;
    double state;
    ArrayList<BufferedImage> images;
    
    public Bomb(int x, int y, GamePanel gamepanel){
        this.x = x;
        this.y = y;
        this.gamepanel = gamepanel;
        exploded = false;
        zone = new Rectangle(0-gamepanel.getRealTileSize(), 0-gamepanel.getRealTileSize(), gamepanel.getRealTileSize()*3, gamepanel.getRealTileSize()*3);
        image = gamepanel.getTilemanager().getMr().getImage("Bomb");
        images = new ArrayList<>();
        images.add(gamepanel.getTilemanager().getMr().getImage("explosion1"));
        images.add(gamepanel.getTilemanager().getMr().getImage("explosion2"));
        images.add(gamepanel.getTilemanager().getMr().getImage("explosion3"));
        timer = 200;
        damage = 5;
        state = 0;

    }

    public void update(){
        if(state == 0){
            timer--;
            if(timer == 0){
                System.out.println("Checke Explosion");
                gamepanel.getCollisionchecker().checkExplosion(this);
                state = 1;
                gamepanel.playSound("bomb");
            }
        }
        else if((int)state == 4){
            exploded = true;
        }
        else{
            System.out.println(state + " ::: " + (int)state);
            image = images.get((int)(state-1));
            state += 1/state;
        }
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

    public int getTimer() {
        return timer;
    }

    public void setTimer(int timer) {
        this.timer = timer;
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
