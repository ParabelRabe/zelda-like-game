package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import zelda.type.game.GamePanel;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.BombCollectible;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.Fairy;
import zelda.type.game.items.HeartCollectible;
import zelda.type.game.items.RubinCollectible;
import zelda.type.game.tiles.MapReader;

public class Bat extends Enemy{

    Direction direction;
    GamePanel gamepanel;
    int maxX, maxY, minX, minY;
    double ndeltaX, ndeltaY;
    public Bat(int x, int y, Collectible drop, GamePanel gamepanel, MapReader mr){
        super(x, y, drop, 1, 2, mr);
        this.gamepanel = gamepanel;
        setDefault();
    }

    public Bat(int x, int y, GamePanel gamepanel, MapReader mr){
        super(x, y, null, 1, 2, mr);
        this.gamepanel = gamepanel;
        Random random = new Random();
        int answer = random.nextInt(5 - 0 + 1) + 0;
        Collectible c;
        switch (answer){
            case 0:
                c = new BombCollectible(mr.getImage("Bomb"), x, y, 1, this.gamepanel);
                break;
            case 1:
                c = new HeartCollectible(mr.getImage("HeartFull"), x, y, 2, this.gamepanel);
                break;
            case 2:
                c = new RubinCollectible(mr.getImage("Rubin1"), x, y, 1, this.gamepanel);
                break;
            case 3:
                c = new RubinCollectible(mr.getImage("Rubin5"), x, y, 5, this.gamepanel);
                break;
            case 4:
                c = new Fairy(mr.getImage("Fairy1"), mr.getImage("Fairy2"), x, y, 8, this.gamepanel);
                break;
            default:
                c = null;
                break;
        }
        setDrop(c);
        setDefault();
    }

    public void setDefault(){
        try {
            images.put("Fledermaus1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Fledermaus1.png")));
            images.put("Fledermaus2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Fledermaus2.png")));
            image = images.get("Fledermaus1");
            nextstate = gamepanel.getRealTileSize();
            direction = Direction.UP;
            zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
            damagezone = new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0 + gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()*1/2);
        } catch (IOException e) {
            e.printStackTrace();
        }
        maxX = gamepanel.getMaxScreenSizeX() - gamepanel.getRealTileSize();
        maxY = gamepanel.getMaxScreenSizeY() - gamepanel.getRealTileSize();
        minX = 0;
        minY = 0;
        speed = 1;
        statedauer = 0;
        nextstate = 2 * gamepanel.getRealTileSize();
    }

    @Override
    public void update() {
        if(stunned == 0){
            statedauer++;
            if(state == 0){
                image = images.get("Fledermaus2");
                if(statedauer >= nextstate && state != 9 && state != 10){
                    double dx = Math.random()*2-1;
                    double dy = Math.random()*2-1;
                    double l = Math.sqrt(dx * dx + dy * dy);
                    ndeltaX = dx/l;
                    ndeltaY = dy/l;
                    state = 1;
                    nextstate = gamepanel.getRealTileSize()*8;
                    statedauer = 0;
                }
            }
            else if (state == 1) {
                double radian = (double) statedauer/nextstate;
                speed = 10 * Math.pow(Math.sin(Math.PI * radian),2);
                setX(getX() + (int)(ndeltaX*speed));
                setY(getY() + (int)(ndeltaY*speed));
                System.out.println(getX() + " : " + getY() + " : " + statedauer + " : " + speed + " : " + radian);
                Random random = new Random();
                int answer = random.nextInt(20 - 0 + 1) + 0;
                if(answer == 2){
                    double dx = Math.random()*2-1;
                    double dy = Math.random()*2-1;
                    double l = Math.sqrt(dx * dx + dy * dy);
                    ndeltaX = dx/l;
                    ndeltaY = dy/l;
                }
                if (statedauer >= nextstate) {
                    state = 0;
                    statedauer = 0;
                    nextstate = 2 * gamepanel.getRealTileSize();
                }
                if(speed < 0){
                    speed = 0;
                }
                if((int)((nextstate - statedauer)%(10-speed)) == 0){
                    if(image == images.get("Fledermaus1")){
                        image = images.get("Fledermaus2");
                    }
                    else{
                        image = images.get("Fledermaus1");
                    }
                }
            }
            else if(state == 9){
                deathanimation();
            }
        }
        else{
            stunned--;
        }
        boolean treffer = gamepanel.getCollisionchecker().checkAllTilesForEnemy(this);
        if(treffer){
            double dx = Math.random()*2-1;
            double dy = Math.random()*2-1;
            double l = Math.sqrt(dx * dx + dy * dy);
            ndeltaX = dx/l;
            ndeltaY = dy/l;
        }

    }

    @Override
    public void draw(Graphics2D g2) {
        if(state != 10){
            g2.drawImage(image, x, y, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
            g2.setColor(new Color(255, 0, 0));
            if(gamepanel.isZoneanzeigen()) g2.fillRect(x + (int)damagezone.getX(), y + (int)damagezone.getY(), (int)damagezone.getWidth(), (int)damagezone.getHeight());
            g2.setColor(new Color(50, 50, 50));
        }
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getMaxX() {
        return maxX;
    }

    public void setMaxX(int maxX) {
        this.maxX = maxX;
    }

    public int getMaxY() {
        return maxY;
    }

    public void setMaxY(int maxY) {
        this.maxY = maxY;
    }

    public int getMinX() {
        return minX;
    }

    public void setMinX(int minX) {
        this.minX = minX;
    }

    public int getMinY() {
        return minY;
    }

    public void setMinY(int minY) {
        this.minY = minY;
    }

    public double getNdeltaX() {
        return ndeltaX;
    }

    public void setNdeltaX(double ndeltaX) {
        this.ndeltaX = ndeltaX;
    }

    public double getNdeltaY() {
        return ndeltaY;
    }

    public void setNdeltaY(double ndeltaY) {
        this.ndeltaY = ndeltaY;
    }
    
    
}
