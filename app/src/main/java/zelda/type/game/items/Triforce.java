package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;

public class Triforce extends Collectible{
    GamePanel gamepanel;
    public Triforce(BufferedImage image, int x, int y, GamePanel gamepanel){
        super(image, new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()), x, y, 0);
    this.gamepanel = gamepanel;
    }

    @Override
    public void addValue(Player p) {
        gamepanel.playSound("item");
        p.getTriforce(this);
    }
}
