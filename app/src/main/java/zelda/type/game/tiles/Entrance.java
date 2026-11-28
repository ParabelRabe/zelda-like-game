package zelda.type.game.tiles;

import java.awt.Rectangle;

public class Entrance {
    int x;
    int y;
    Rectangle zone;
    int dungeonMapNumber;

    public Entrance(int x, int y, Rectangle zone, int dungeonMapNumber){
        this.x = x;
        this.y = y;
        this.zone = zone;
        this.dungeonMapNumber = dungeonMapNumber;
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

    public int getDungeonMapNumber() {
        return dungeonMapNumber;
    }

    public void setDungeonMapNumber(int dungeonMapNumber) {
        this.dungeonMapNumber = dungeonMapNumber;
    }
    


    
}
