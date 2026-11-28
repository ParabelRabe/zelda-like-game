package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import zelda.type.game.GamePanel;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.BombCollectible;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.Fairy;
import zelda.type.game.items.HeartCollectible;
import zelda.type.game.items.RubinCollectible;
import zelda.type.game.tiles.MapReader;

public class Stalfos extends Enemy {

    Direction direction;
    GamePanel gamepanel;
    public Stalfos(int x, int y, Collectible drop, GamePanel gamepanel, MapReader mr){
        super(x, y, drop, 1, 15, mr);
        this.gamepanel = gamepanel;
        setDefault();
    }

    public Stalfos(int x, int y, GamePanel gamepanel, MapReader mr){
        super(x, y, null, 1, 15, mr);
        this.gamepanel = gamepanel;
        Random random = new Random();
        int answer = random.nextInt(5 - 0 + 1) + 0;
        Collectible c;
        switch (answer){
            case 0:
                c = new BombCollectible(mr.getImage("Bomb"), x, y, 1, this.gamepanel);
                break;
            case 1:
                c = new HeartCollectible(mr.getImage("HeartFull"), x, y, 2, this.gamepanel);
                break;
            case 2:
                c = new RubinCollectible(mr.getImage("Rubin1"), x, y, 1, this.gamepanel);
                break;
            case 3:
                c = new RubinCollectible(mr.getImage("Rubin5"), x, y, 5, this.gamepanel);
                break;
            case 4:
                c = new Fairy(mr.getImage("Fairy1"), mr.getImage("Fairy2"), x, y, 8, this.gamepanel);
                break;
            default:
                c = null;
                break;
        }
        setDrop(c);
        setDefault();
    }

    public void setDefault(){
        try {
            images.put("Stalfos", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Stalfos.png")));
            images.put("Stalfos2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Stalfos2.png")));
            images.put("Stalfosd", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Stalfosd.png")));
            images.put("Stalfos2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Stalfos2d.png")));
            image = images.get("Stalfos");
            nextstate = gamepanel.getRealTileSize();
            direction = Direction.UP;
            zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
            //zone = new Rectangle(0 + gamepanel.getRealTileSize()*1/16, 0 + gamepanel.getRealTileSize()*1/16, gamepanel.getRealTileSize()*14/16, gamepanel.getRealTileSize()*14/16);

            damagezone = zone;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update() {
        if(stunned == 0){
            if(statedauer%8 == 0){
                if(image == images.get("Stalfos") || image == images.get("Stalfosd")){
                    image = images.get("Stalfos2");
                }
                else{
                    image = images.get("Stalfos");
                }
            }
            if(invisible > 0){
                invisible--;
                if(statedauer%4 == 0){
                    if(image == images.get("Stalfos")){
                        image = images.get("Stalfosd");
                    }
                    else if(image == images.get("Stalfos2")){
                        image = images.get("Stalfos2d");
                    }
                    else if(image == images.get("Stalfos2d")){
                        image = images.get("Stalfos2");
                    }
                    else if(image == images.get("Stalfosd")){
                        image = images.get("Stalfos");
                    }
                }
            }
            statedauer++;
            if (state == 0) {
                switch (direction){
                    case Direction.UP:
                        x--;
                        x--;
                        break;
                    case Direction.DOWN:
                        x++;
                        x++;
                        break;
                    case Direction.LEFT:
                        y--;
                        y--;
                        break;
                    default:
                        y++;
                        y++;
                        break;
                } 
            }
            else if(state == 9){
                deathanimation();
            }
            if(statedauer == nextstate && state != 9 && state != 10){
                Random random = new Random();
                int answer = random.nextInt(3 - 0 + 1) + 0;
                direction = switch (answer) {
                    case 0 -> Direction.DOWN;
                    case 1 -> Direction.UP;
                    case 2 -> Direction.LEFT;
                    default -> Direction.RIGHT;
                };
                Random random2 = new Random();
                int answer2 = random2.nextInt(6 - 3 + 1) + 0;
                nextstate = answer2 * gamepanel.getRealTileSize();
                statedauer = 0;
            }
            boolean t = gamepanel.getCollisionchecker().checkAllTilesForEnemy(this);
            if(t){
                /*
                direction = switch (direction) {
                    case Direction.RIGHT -> Direction.DOWN;
                    case Direction.LEFT -> Direction.UP;
                    case Direction.DOWN -> Direction.LEFT;
                    default -> Direction.RIGHT;
                };
                */
                Random random = new Random();
                int answer = random.nextInt(3 - 0 + 1) + 0;
                direction = switch (answer) {
                    case 0 -> Direction.DOWN;
                    case 1 -> Direction.UP;
                    case 2 -> Direction.LEFT;
                    default -> Direction.RIGHT;
                };
                Random random2 = new Random();
                int answer2 = random2.nextInt(6 - 3 + 1) + 0;
                nextstate = answer2 * gamepanel.getRealTileSize();
                statedauer = 0;
            }
        }
        else{
            stunned--;
        }

    }

    @Override
    public void draw(Graphics2D g2) {
        if(state != 10){
            g2.drawImage(image, x, y, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
            g2.setColor(new Color(255, 0, 0));
            if(gamepanel.isZoneanzeigen()) g2.fillRect(x + (int)damagezone.getX(), y + (int)damagezone.getY(), (int)damagezone.getWidth(), (int)damagezone.getHeight());
            g2.setColor(new Color(50, 50, 50));
        }
    }
    
}
