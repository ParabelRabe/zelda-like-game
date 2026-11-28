package zelda.type.game.roomobjects;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;
import zelda.type.game.enums.Direction;
import zelda.type.game.tiles.MapReader;

public class SwitchDoor extends Door{

    Block block;
    boolean wirdlocked;
    public SwitchDoor(boolean locked, Block block, Direction ausrichtung, int partnerdoor, Direction partnerdoorausrichtung, GamePanel gamepanel, MapReader mr){
        super(locked, ausrichtung, partnerdoor, partnerdoorausrichtung, gamepanel, mr);
        this.block = block;
        wirdlocked = false;
        switch(ausrichtung){
            case Direction.UP: 
                image = mr.getImage("SwitchDoor1");
                openimage = mr.getImage("OpenDoor1");
                openimageOverlay = mr.getImage("OpenDoor1o");
                break;
            case Direction.LEFT:
                image = mr.getImage("SwitchDoor4");
                openimage = mr.getImage("OpenDoor4");
                openimageOverlay = mr.getImage("OpenDoor4o");
                break;
            case Direction.RIGHT:
                image = mr.getImage("SwitchDoor2");
                openimage = mr.getImage("OpenDoor2");
                openimageOverlay = mr.getImage("OpenDoor2o");
                break;
            case Direction.DOWN:
                image = mr.getImage("SwitchDoor3");
                openimage = mr.getImage("OpenDoor3");
                openimageOverlay = mr.getImage("OpenDoor3o");
                break;
        }
    }
    public SwitchDoor(boolean locked, Direction ausrichtung, int partnerdoor, Direction partnerdoorausrichtung, GamePanel gamepanel, MapReader mr){
        super(locked, ausrichtung, partnerdoor, partnerdoorausrichtung, gamepanel, mr);
        this.block = null;
        wirdlocked = false;
        switch(ausrichtung){
            case Direction.UP: 
                image = mr.getImage("SwitchDoor1");
                openimage = mr.getImage("OpenDoor1");
                openimageOverlay = mr.getImage("OpenDoor1o");
                break;
            case Direction.LEFT:
                image = mr.getImage("SwitchDoor4");
                openimage = mr.getImage("OpenDoor4");
                openimageOverlay = mr.getImage("OpenDoor4o");
                break;
            case Direction.RIGHT:
                image = mr.getImage("SwitchDoor2");
                openimage = mr.getImage("OpenDoor2");
                openimageOverlay = mr.getImage("OpenDoor2o");
                break;
            case Direction.DOWN:
                image = mr.getImage("SwitchDoor3");
                openimage = mr.getImage("OpenDoor3");
                openimageOverlay = mr.getImage("OpenDoor3o");
                break;
        }
    }

    @Override
    public boolean checkOpen(Player p, GamePanel gamepanel){
        if(block != null){
                if(block.isMovable()){
                return false;
            }
            open(gamepanel);
            return true;
        }
        return false;
    }
    @Override
    public void open(GamePanel gamepanel){
        if(!wirdlocked){
            wirdlocked = true;
            Thread t = new Thread(() -> {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                locked = false;
                openPartnerDoor(gamepanel);
            });
            t.start();
            gamepanel.playSound("mysterySolved");
        }
    }

    public Block getBlock() {
        return block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }
    
}
