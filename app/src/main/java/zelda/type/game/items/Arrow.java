package zelda.type.game.items;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import zelda.type.game.GamePanel;
import zelda.type.game.enums.Direction;

public class Arrow {
   int x, y;
    Rectangle zone;
    BufferedImage image;
    GamePanel gamepanel;
    int damage;
    boolean exploded;
    double state;
    ArrayList<BufferedImage> images;
    Direction direction;
    int timer = 500;
    
    public Arrow(int x, int y, Direction direction, GamePanel gamepanel){
        this.x = x;
        this.y = y;
        this.gamepanel = gamepanel;
        exploded = false;
        zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
        image = gamepanel.getTilemanager().getMr().getImage("Arrow");
        images = new ArrayList<>();
        damage = 5;
        state = 0;
        this.direction = direction;
        switch(direction){
            case Direction.UP:
                zone = new Rectangle(0+gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize());
                images.add(rotate(90*3, gamepanel.getTilemanager().getMr().getImage("arrowEnd")));
                image = rotate(90*3, image);
                break;
            case Direction.DOWN:
                zone = new Rectangle(0+gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize());
                images.add(rotate(90, gamepanel.getTilemanager().getMr().getImage("arrowEnd")));
                image = rotate(90, image);
                break;
            case Direction.LEFT:
                zone = new Rectangle(0, 0+gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()*1/2);
                images.add(rotate(180, gamepanel.getTilemanager().getMr().getImage("arrowEnd")));
                image = rotate(180, image);
                break;
            case Direction.RIGHT:
                zone = new Rectangle(0, 0+gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()*1/2);
                images.add(rotate(0, gamepanel.getTilemanager().getMr().getImage("arrowEnd")));
                image = rotate(0, image);
                break;
        }
    }

    public BufferedImage rotate(int degree, BufferedImage i){
        BufferedImage ima = i;
        double rads = Math.toRadians(degree);
        AffineTransform tx = new AffineTransform();
        tx.rotate(rads, ima.getWidth()/2, ima.getHeight()/2);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
        return op.filter(ima, null);
    }

    public void update(){
        if((int)state == 0){
            switch(direction){
                case Direction.UP:
                    y-=5;
                    break;
                case Direction.DOWN:
                    y+=5;
                    break;
                case Direction.LEFT:
                    x-=5;
                    break;
                case Direction.RIGHT:
                    x+=5;
                    break;
            }
            boolean treffer = gamepanel.getCollisionchecker().checkArrow(this);
            if(treffer){
                state = 1;
            }
        }
        else if((int)state == 2){
            exploded = true;
        }
        else{
            if(image != images.get((int)(state-1))){
                image = images.get((int)(state-1));
                switch(direction){
                    case Direction.UP:
                        y = y-(int)zone.getHeight()/2;
                        break;
                    case Direction.DOWN:
                        y = y+(int)zone.getHeight()/2;
                        break;
                    case Direction.LEFT:
                        x = x-(int)zone.getWidth()/2;
                        break;
                    case Direction.RIGHT:
                        x = x+(int)zone.getWidth()/2;
                        break;
                }
            }
            state = state + 0.25;
            System.out.println(state);
        }
        if(timer == 0){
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

