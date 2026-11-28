package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import zelda.type.game.GamePanel;
import zelda.type.game.enums.Direction;

public class Spike{
    BufferedImage image;
    GamePanel gamepanel;
    Rectangle zone;
    int x, y;
    int startX, startY;
    Direction direction;
    int state;
    int damage;
    
    public Spike(int x, int y, GamePanel gamepanel){
        this.gamepanel = gamepanel;
        startX = x;
        startY = y;
        this.x = startX;
        this.y = startY;
        setDefault();
    }

    public void setDefault(){
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/spike.png"));
            zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
        } catch (IOException e) {
            e.printStackTrace();
        }
        state = 1;
        damage = 1;
    }

    public void update() {
        if (state == 1) {
            direction = gamepanel.getCollisionchecker().checkSpike(gamepanel.getPlayer(), this);
            if(direction != null){
                state = 2;
            }
        }
        else if(state == 2){
            switch (direction){
                case Direction.UP:
                    if(y <= gamepanel.getMaxScreenSizeY()/2){
                        state = 3;
                    }
                    else{
                        y-=5;
                    }
                    break;
                case Direction.DOWN:
                    if(y >= (gamepanel.getMaxScreenSizeY()/2)-gamepanel.getRealTileSize()){
                        state = 3;
                    }
                    else{
                        y+=5;
                    }
                    break;
                case Direction.LEFT:
                    if(x <= gamepanel.getMaxScreenSizeX()/2){
                        state = 3;
                    }
                    else{
                        x-=5;
                    }
                    break;
                case Direction.RIGHT:
                    if(x >= (gamepanel.getMaxScreenSizeX()/2)-gamepanel.getRealTileSize()){
                        state = 3;
                    }
                    else{
                        x+=5;
                    }
                    break;
            }
        }
        else if(state == 3){
            switch (direction){
                case Direction.UP:
                    if(y >= startY){
                        state = 1;
                    }
                    else{
                        y+=2;
                    }
                    break;
                case Direction.DOWN:
                    if(y <= startY){
                        state = 1;
                    }
                    else{
                        y-=2;
                    }
                    break;
                case Direction.LEFT:
                    if(x >= startX){
                        state = 1;
                    }
                    else{
                        x+=2;
                    }
                    break;
                case Direction.RIGHT:
                    if(x <= startX){
                        state = 1;
                    }
                    else{
                        x-=2;
                    }
                    break;
            }
        }
    }

    public void draw(Graphics2D g2) {
        g2.drawImage(image, x, y, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
        g2.setColor(new Color(255, 0, 0));
        if(gamepanel.isZoneanzeigen()) g2.fillRect(x + (int)zone.getX(), y + (int)zone.getY(), (int)zone.getWidth(), (int)zone.getHeight());
        g2.setColor(new Color(50, 50, 50));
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

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }


    

}
