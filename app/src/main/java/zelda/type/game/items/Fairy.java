package zelda.type.game.items;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Player;

public class Fairy extends Collectible{
    BufferedImage image2;
    BufferedImage image3;
    GamePanel gamepanel;
    int zaehler;
    public Fairy(BufferedImage image, BufferedImage image2, int x, int y, int value, GamePanel gamepanel){
        super(image, new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()), x, y, value);
        this.image2 = image2;
        this.image3 = image;
        this.gamepanel = gamepanel;
        this.image = image2;
        zaehler = 0;
    }

    @Override
    public void addValue(Player p) {
        p.addHeart(value);
        gamepanel.playSound("fairy");
    }

    public void update(){
        zaehler++;
        if(zaehler%8 == 0){
            if(image == image2){
            image = image3;
            }
            else{
                image = image2;
            }
            zaehler = 0;
        }
    }
    
}
