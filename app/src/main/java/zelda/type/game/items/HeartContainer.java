package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;

public class HeartContainer extends Collectible{
    GamePanel gamepanel;
    public HeartContainer(BufferedImage image, int x, int y, int value, GamePanel gamepanel){
        super(image, new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()), x, y, value);
        this.gamepanel = gamepanel;
    }

    @Override
    public void addValue(Player p) {
        System.out.println("addHeartContainer");
        p.addMaxHearts(value);
        gamepanel.playSound("heartcontainer");
    }
    
}
