package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;

public class MapCollectible extends Collectible{
    GamePanel gamepanel;
    public MapCollectible(BufferedImage image, int x, int y, int value, GamePanel gamepanel){
        super(image, new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()), x, y, value);
        this.gamepanel = gamepanel;
    }

    @Override
    public void addValue(Player p) {
        p.setHasMap(true);
        gamepanel.playSound("map");
    }
    
}
