package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;

public class Sword {
    int x, y;
    BufferedImage image;
    Rectangle zone;
    int damage;
    GamePanel gamepanel;

    public Sword(int x, int y, int damage, GamePanel gamepanel){
        try {
            this.image = gamepanel.getTilemanager().getMr().getImage("Sword");
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.zone = new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*2/4, gamepanel.getRealTileSize());
        this.x = x;
        this.y = y;
        this.damage = damage;
        this.gamepanel = gamepanel;
    }

    public void rotate(int degree){
        try {
            this.image = gamepanel.getTilemanager().getMr().getImage("Sword");
        } catch (Exception e) {
            e.printStackTrace(); 
        }
        double rads = Math.toRadians(degree);
        AffineTransform tx = new AffineTransform();
        tx.rotate(rads, image.getWidth()/2, image.getHeight()/2);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
        image = op.filter(image, null);
        if(((degree/90)%4)%2 == 0){
            this.zone = new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*2/4, gamepanel.getRealTileSize());
        }
        else{
            this.zone = new Rectangle(0, 0  + gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()*2/4);
        }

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

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
    


}
