package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

import zelda.type.game.GamePanel;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.BombCollectible;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.Fairy;
import zelda.type.game.items.HeartCollectible;
import zelda.type.game.items.RubinCollectible;
import zelda.type.game.tiles.MapReader;

public class Slime extends Enemy{

    Direction direction;
    GamePanel gamepanel;
    public Slime(int x, int y, Collectible drop, GamePanel gamepanel, MapReader mr){
        super(x, y, drop, 1, 2, mr);
        this.gamepanel = gamepanel;
        setDefault(mr);
    }

    public Slime(int x, int y, GamePanel gamepanel, MapReader mr){
        super(x, y, null, 1, 2, mr);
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
        setDefault(mr);
    }

    public void setDefault(MapReader mr){
        images.put("Slime1", mr.getImage("Slime1"));
        images.put("Slime2", mr.getImage("Slime2"));
        image = images.get("Slime1");
        nextstate = gamepanel.getRealTileSize();
        direction = Direction.UP;
        zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
        damagezone = new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0 + gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()*1/2);
    }

    @Override
    public void update() {
        if(stunned == 0){
            if(statedauer%8 == 0){
                if(image == images.get("Slime1")){
                    image = images.get("Slime2");
                }
                else{
                    image = images.get("Slime1");
                }
            }
            statedauer++;
            if(state == 0){
                statedauer+=1;
            }
            else if (state == 1) {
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
                state = (state + 1)%2;
                Random random = new Random();
                int answer = random.nextInt(3 - 0 + 1) + 0;
                direction = switch (answer) {
                    case 0 -> Direction.DOWN;
                    case 1 -> Direction.UP;
                    case 2 -> Direction.LEFT;
                    default -> Direction.RIGHT;
                };
                statedauer = 0;
            }
        }
        else{
            stunned--;
        }
        gamepanel.getCollisionchecker().checkAllTilesForEnemy(this);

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
