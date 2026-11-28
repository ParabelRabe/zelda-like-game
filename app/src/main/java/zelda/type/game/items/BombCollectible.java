package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;

public class BombCollectible extends Collectible{

    public BombCollectible(BufferedImage image, int x, int y, int value, GamePanel gamepanel){
        super(image, new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0 + gamepanel.getRealTileSize()*1/16, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()*14/16), x, y, value);
    }

    @Override
    public void addValue(Player p) {
        p.addBomb(value);
    }
    
}
