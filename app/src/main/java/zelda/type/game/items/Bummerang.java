package zelda.type.game.items;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Entity;
import zelda.type.game.enums.Direction;

public class Bummerang {
    int x, y;
    Rectangle zone;
    BufferedImage image;
    GamePanel gamepanel;
    int damage;
    boolean exploded;
    double state;
    Direction direction;
    int distance;
    int startX;
    int startY;
    double ndeltaX;
    double ndeltaY;
    int zielY;
    Entity target;
    int degree;
    int speed;
    
    public Bummerang(int x, int y, Direction direction, Entity target, GamePanel gamepanel){
        this.x = x;
        this.y = y;
        this.startX = x;
        this.startY = y;
        ndeltaX = 0;
        ndeltaY = 0;
        this.gamepanel = gamepanel;
        exploded = false;
        zone = new Rectangle(gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()/2, gamepanel.getRealTileSize()/2);
        image = gamepanel.getTilemanager().getMr().getImage("Bummerang");
        damage = 0;
        state = 0;
        distance = 4*gamepanel.getRealTileSize();
        this.direction = direction;
        this.target = target;
        degree = 0;
        speed = 10;
    }
    public Bummerang(int x, int y, int zielX, int zielY, Entity target, GamePanel gamepanel){
        this.x = x;
        this.y = y;
        this.startX = x;
        this.startY = y;
        this.gamepanel = gamepanel;
        exploded = false;
        zone = new Rectangle(gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()/2, gamepanel.getRealTileSize()/2);
        image = gamepanel.getTilemanager().getMr().getImage("Bummerang");
        damage = 0;
        state = 0;
        speed = 10;
        distance = 4*gamepanel.getRealTileSize();
        this.target = target;
        degree = 0;
        double deltaX = (zielX-x);
        double deltaY = (zielY-y);
        double l = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        ndeltaX = deltaX/l;
        ndeltaY = deltaY/l;
    }

    public void rotate(int degree){
        try {
            this.image = gamepanel.getTilemanager().getMr().getImage("Bummerang");
        } catch (Exception e) {
            e.printStackTrace(); 
        }
        double rads = Math.toRadians(degree);
        AffineTransform tx = new AffineTransform();
        tx.rotate(rads, image.getWidth()/2, image.getHeight()/2);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
        image = op.filter(image, null);
    }

    public void update(){
        degree = (degree + 5)%360;
        rotate(degree);
        if((int)state == 0){
            boolean dist1 = false;
            if(direction != null){
                switch(direction){
                    case Direction.UP:
                        if(y <= startY-distance){
                            dist1 = true;
                        }
                        else{
                            y-=speed;
                        }
                        break;
                    case Direction.DOWN:
                        if(y >= startY+distance){
                            dist1 = true;
                        }
                        else{
                            y+=speed;
                        }
                        break;
                    case Direction.LEFT:
                        if(x <= startX-distance){
                            dist1 = true;
                        }
                        else{
                            x-=speed;
                        }
                        break;
                    case Direction.RIGHT:
                        if(x >= startX+distance){
                            dist1 = true;
                        }
                        else{
                            x+=speed;
                        }
                        break;
                    default:
                        break;
                }
            }
            else{
                if(Math.sqrt((x-startX)*(x-startX)+(y-startY)*(y-startY)) > distance){
                    dist1 = true;
                }
                else{
                    setX(getX() + (int)(ndeltaX*speed));
                    setY(getY() + (int)(ndeltaY*speed));
                }
            }
            
            boolean treffer = gamepanel.getCollisionchecker().checkBummerang(this);
            if(treffer || dist1){
                state = 3;
            }
        }
        else if((int)state == 4){
            exploded = true;
        }
        else if((int)state == 3){
            int EX = target.getX() + (int) target.getZone().getX() + (int)(0.5*((target.getX() + (int) target.getZone().getX() + (int) target.getZone().getWidth() -(target.getX() + (int) target.getZone().getX()))));
            int EY = target.getY() + (int) target.getZone().getY() + (int)(0.5*((target.getY() + (int) target.getZone().getY() + (int) target.getZone().getHeight() -(target.getY() + (int) target.getZone().getY()))));
            int BX = getX() + (int) getZone().getX() + (int)(0.5*((getX() + (int) getZone().getX() + (int) getZone().getWidth() -(getX() + (int) getZone().getX()))));
            int BY = getY() + (int) getZone().getY() + (int)(0.5*((getY() + (int) getZone().getY() + (int) getZone().getHeight() -(getY() + (int) getZone().getY()))));
            double deltaX = (EX-BX);
            double deltaY = (EY-BY);
            double l = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
            double ndeltaX = deltaX/l;
            double ndeltaY = deltaY/l;
            setX(getX() + (int)(ndeltaX*speed));
            setY(getY() + (int)(ndeltaY*speed));
            if(target.getX() - gamepanel.getRealTileSize()/2 < x && x < target.getX() + gamepanel.getRealTileSize()/2 && target.getY() - gamepanel.getRealTileSize()/2 < y && y < target.getY() + gamepanel.getRealTileSize()/2 ){
                state = 4;
            }
        }
        else{
            state = state + 0.25;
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

    public double getState() {
        return state;
    }

    public void setState(double state) {
        this.state = state;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public int getStartX() {
        return startX;
    }

    public void setStartX(int startX) {
        this.startX = startX;
    }

    public int getStartY() {
        return startY;
    }

    public void setStartY(int startY) {
        this.startY = startY;
    }

    public Entity getTarget() {
        return target;
    }

    public void setTarget(Entity target) {
        this.target = target;
    }
    public int getZielY() {
        return zielY;
    }
    public void setZielY(int zielY) {
        this.zielY = zielY;
    }
    public int getDegree() {
        return degree;
    }
    public void setDegree(int degree) {
        this.degree = degree;
    }
    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }


    
}

