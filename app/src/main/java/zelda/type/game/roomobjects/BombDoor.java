package zelda.type.game.roomobjects;

import java.awt.Rectangle;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.Bomb;
import zelda.type.game.tiles.MapReader;

public class BombDoor extends Door{
    public BombDoor(boolean locked, Direction ausrichtung, int partnerdoor, Direction partnerdoorausrichtung, GamePanel gamepanel, MapReader mr){
        super(locked, ausrichtung, partnerdoor, partnerdoorausrichtung, gamepanel, mr);
        switch(ausrichtung){
            case Direction.UP: 
                image = mr.getImage("BombDoor1");
                openimage = mr.getImage("HoleDoor1");
                openimageOverlay = mr.getImage("HoleDoor1o");
                break;
            case Direction.LEFT:
                image = mr.getImage("BombDoor4");
                openimage = mr.getImage("HoleDoor4");
                openimageOverlay = mr.getImage("HoleDoor4o");
                break;
            case Direction.RIGHT:
                image = mr.getImage("BombDoor2");
                openimage = mr.getImage("HoleDoor2");
                openimageOverlay = mr.getImage("HoleDoor2o");
                break;
            case Direction.DOWN:
                image = mr.getImage("BombDoor3");
                openimage = mr.getImage("HoleDoor3");
                openimageOverlay = mr.getImage("HoleDoor3o");
                break;
        }
    }

    @Override
    public boolean checkOpen(Player p, GamePanel gamepanel){
        return false;
    }

    public boolean openPerBomb(Bomb b, GamePanel gamepanel){
        Rectangle echteExplosion = new Rectangle((int)(b.getX() + b.getZone().getX()), (int)(b.getY() + b.getZone().getY()), (int)(b.getZone().getWidth()), (int)(b.getZone().getHeight()));
        Rectangle echteDoor = new Rectangle((int)(getX() + getZone().getX()), (int)(getY() + getZone().getY()), (int)(getZone().getWidth()), (int)(getZone().getHeight()));
        return gamepanel.getCollisionchecker().check2Rectangle(echteExplosion, echteDoor);
    }
}
