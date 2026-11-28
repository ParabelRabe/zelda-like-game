package zelda.type.game.roomobjects;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;
import zelda.type.game.enums.Direction;
import zelda.type.game.tiles.MapReader;

public class NormDoor extends Door{

    public NormDoor(boolean locked, Direction ausrichtung, int partnerdoor, Direction partnerdoorausrichtung, GamePanel gamepanel, MapReader mr){
        super(locked, ausrichtung, partnerdoor, partnerdoorausrichtung, gamepanel, mr);
        switch(ausrichtung){
            case Direction.UP: 
                image = mr.getImage("KeyDoor1");
                openimage = mr.getImage("OpenDoor1");
                openimageOverlay = mr.getImage("OpenDoor1o");
                break;
            case Direction.LEFT:
                image = mr.getImage("KeyDoor4");
                openimage = mr.getImage("OpenDoor4");
                openimageOverlay = mr.getImage("OpenDoor4o");
                break;
            case Direction.RIGHT:
                image = mr.getImage("KeyDoor2");
                openimage = mr.getImage("OpenDoor2");
                openimageOverlay = mr.getImage("OpenDoor2o");
                break;
            case Direction.DOWN:
                image = mr.getImage("KeyDoor3");
                openimage = mr.getImage("OpenDoor3");
                openimageOverlay = mr.getImage("OpenDoor3o");
                break;
        }
        this.locked = false;
    }

    @Override
    public boolean checkOpen(Player p, GamePanel gamepanel){
        if(p.getValueKey() > 0){
            p.removeKey(1);
            open(gamepanel);
            return true;
        }
        return false;
    }
}
