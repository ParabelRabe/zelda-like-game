package zelda.type.game.roomobjects;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;
import zelda.type.game.enums.Direction;
import zelda.type.game.tiles.MapReader;

public class Door {
    BufferedImage image;
    BufferedImage openimage;
    BufferedImage openimageOverlay;
    int x;
    int y;
    boolean locked;
    Rectangle zone;
    Rectangle openzone1;
    Rectangle openzone2;
    int partnerdoor;
    Direction ausrichtung;
    Direction partnerdoorausrichtung;
    GamePanel gamepanel;
    MapReader mr;

    public Door(boolean locked, Direction ausrichtung, int partnerdoor, Direction partnerdoorausrichtung, GamePanel gamepanel, MapReader mr){
        this.locked = locked;
        this.ausrichtung = ausrichtung;
        this.partnerdoor = partnerdoor;
        this.partnerdoorausrichtung = partnerdoorausrichtung;
        this.gamepanel = gamepanel;
        this.mr = mr;
        openimageOverlay = mr.getImage("Block");
        openimage = mr.getImage("Block");
        switch(ausrichtung){
            case Direction.UP:
                openzone1 = new Rectangle(0, 0, gamepanel.getRealTileSize()/2, (int)(gamepanel.getRealTileSize()*1.7));
                openzone2 = new Rectangle((int)(gamepanel.getRealTileSize()*1.5), 0, gamepanel.getRealTileSize()/2, (int)(gamepanel.getRealTileSize()*1.7));
                zone = new Rectangle(0-(int)(gamepanel.getRealTileSize()*0.3), 0, gamepanel.getRealTileSize()*2, (int)(gamepanel.getRealTileSize()*1.7));
                image = mr.getImage("NoDoor1");
                x = 7 * gamepanel.getRealTileSize();
                y = 0 * gamepanel.getRealTileSize();
                break;
            case Direction.LEFT:
                openzone1 = new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()/2);
                openzone2 = new Rectangle(0, (int)(gamepanel.getRealTileSize()*1.5), gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()/2);
                zone = new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2);
                image = mr.getImage("NoDoor4");
                x = 0 * gamepanel.getRealTileSize();
                y = (int)(4.5 * gamepanel.getRealTileSize());
                break;
            case Direction.RIGHT:
                openzone1 = new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()/2);
                openzone2 = new Rectangle(0, (int)(gamepanel.getRealTileSize()*1.5), gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()/2);
                zone = new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2);
                image = mr.getImage("NoDoor2");
                x = 14 * gamepanel.getRealTileSize();
                y = (int)(4.5 * gamepanel.getRealTileSize());
                break;
            case Direction.DOWN:
                openzone1 = new Rectangle(0, 0, gamepanel.getRealTileSize()/2, gamepanel.getRealTileSize()*2);
                openzone2 = new Rectangle((int)(gamepanel.getRealTileSize()*1.5), 0, gamepanel.getRealTileSize()/2, gamepanel.getRealTileSize()*2);
                zone = new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2);
                image = mr.getImage("NoDoor3");
                x = 7 * gamepanel.getRealTileSize();
                y = 9 * gamepanel.getRealTileSize();
                break;
        }
    }

    public boolean checkOpen(Player p, GamePanel gamepanel){
        open(gamepanel);
        return true;
    }

    public void open(GamePanel gamepanel){
        locked = false;
        openPartnerDoor(gamepanel);
        gamepanel.playSound("mysterySolved");
    }

    public void openPartnerDoor(GamePanel gamepanel){
        if(partnerdoor != -1){
            Door[] partnerdoors = gamepanel.getTilemanager().getAllmaps().get(partnerdoor).getDoors();
            for(Door d : partnerdoors){
                if(d.getAusrichtung() == partnerdoorausrichtung){
                    d.setLocked(false);
                }
            }
        }
    }

    public void close(){
        locked = true;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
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

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public int getPartnerdoor() {
        return partnerdoor;
    }

    public void setPartnerdoor(int partnerdoor) {
        this.partnerdoor = partnerdoor;
    }

    public Direction getAusrichtung() {
        return ausrichtung;
    }

    public void setAusrichtung(Direction ausrichtung) {
        this.ausrichtung = ausrichtung;
    }

    public Direction getPartnerdoorausrichtung() {
        return partnerdoorausrichtung;
    }

    public void setPartnerdoorausrichtung(Direction partnerdoorausrichtung) {
        this.partnerdoorausrichtung = partnerdoorausrichtung;
    }

    public BufferedImage getOpenimage() {
        return openimage;
    }

    public void setOpenimage(BufferedImage openimage) {
        this.openimage = openimage;
    }

    public Rectangle getOpenzone1() {
        return openzone1;
    }

    public void setOpenzone1(Rectangle openzone1) {
        this.openzone1 = openzone1;
    }

    public Rectangle getOpenzone2() {
        return openzone2;
    }

    public void setOpenzone2(Rectangle openzone2) {
        this.openzone2 = openzone2;
    }

    public BufferedImage getOpenimageOverlay() {
        return openimageOverlay;
    }

    public void setOpenimageOverlay(BufferedImage openimageOverlay) {
        this.openimageOverlay = openimageOverlay;
    }

    

    

    

    
    
}
