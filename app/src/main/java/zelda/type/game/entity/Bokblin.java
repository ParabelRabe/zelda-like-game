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
import zelda.type.game.items.Bummerang;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.Fairy;
import zelda.type.game.items.HeartCollectible;
import zelda.type.game.items.RubinCollectible;
import zelda.type.game.tiles.MapReader;

public class Bokblin extends Enemy {

    Direction direction;
    GamePanel gamepanel;
    Thread t;
    public Bokblin(int x, int y, Collectible drop, GamePanel gamepanel, MapReader mr){
        super(x, y, drop, 2, 15, mr);
        this.gamepanel = gamepanel;
        setDefault();
    }

    public Bokblin(int x, int y, GamePanel gamepanel, MapReader mr){
        super(x, y, null, 2, 15, mr);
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
            images.put("BokblinUp", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinUp.png")));
            images.put("BokblinUp2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinUp2.png")));
            images.put("BokblinDown", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinDown.png")));
            images.put("BokblinDown2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinDown2.png")));
            images.put("BokblinRight", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinRight.png")));
            images.put("BokblinRight2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinRight2.png")));
            images.put("BokblinLeft", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinLeft.png")));
            images.put("BokblinLeft2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinLeft2.png")));
            images.put("BokblinUpd", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinUpd.png")));
            images.put("BokblinUp2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinUp2d.png")));
            images.put("BokblinDownd", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinDownd.png")));
            images.put("BokblinDown2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinDown2d.png")));
            images.put("BokblinRightd", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinRightd.png")));
            images.put("BokblinRight2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinRight2d.png")));
            images.put("BokblinLeftd", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinLeftd.png")));
            images.put("BokblinLeft2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/BokblinLeft2d.png")));
            image = images.get("BokblinDown");
            nextstate = gamepanel.getRealTileSize();
            direction = Direction.UP;
            zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
            //zone = new Rectangle(0 + gamepanel.getRealTileSize()*1/16, 0 + gamepanel.getRealTileSize()*1/16, gamepanel.getRealTileSize()*14/16, gamepanel.getRealTileSize()*14/16);
            damagezone = zone;
            hasBummerang = true;
            t = null;
            state = 4;
            invisible = 0;
            stunned = 0;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update() {
        if(stunned == 0){
            statedauer++;
            if (state == 0) {
                switch (direction){
                    case Direction.UP:
                        y--;
                        y--;
                        if(statedauer%8 == 0){
                            if(image == images.get("BokblinUp") || image == images.get("BokblinUpd")){
                                image = images.get("BokblinUp2");
                            }
                            else if(statedauer%8 == 0){
                                image = images.get("BokblinUp");
                            }
                        }
                        break;
                    case Direction.DOWN:
                        y++;
                        y++;
                        if(statedauer%8 == 0){
                            if(image == images.get("BokblinDown") || image == images.get("BokblinDownd")){
                                image = images.get("BokblinDown2");
                            }
                            else{
                                image = images.get("BokblinDown");
                            }
                        }
                        break;
                    case Direction.LEFT:
                        x--;
                        x--;
                        if(statedauer%8 == 0){
                            if(image == images.get("BokblinLeft") || image == images.get("BokblinLeftd")){
                                image = images.get("BokblinLeft2");
                            }
                            else{
                                image = images.get("BokblinLeft");
                            }
                        }
                        break;
                    default:
                        x++;
                        x++;
                        if(statedauer%8 == 0){
                            if(image == images.get("BokblinRight") || image == images.get("BokblinRightd")){
                                image = images.get("BokblinRight2");
                            }
                            else if(statedauer%8 == 0){
                                image = images.get("BokblinRight");
                            }
                        }
                        break;
                }
                //System.out.println(statedauer +" von " + nextstate);
                if(statedauer == nextstate){
                    state = 1;
                    statedauer = 0;
                    nextstate = gamepanel.getRealTileSize()/2;
                }
            }
            else if(state == 1){
                switch (direction){
                    case Direction.UP:
                        image = images.get("BokblinUp");
                        break;
                    case Direction.DOWN:
                        image = images.get("BokblinDown");
                        break;
                    case Direction.LEFT:
                        image = images.get("BokblinLeft");
                        break;
                    default:
                        image = images.get("BokblinRight");
                        break;
                }
                if(statedauer == nextstate){
                    state = 2;
                    statedauer = 0;
                    nextstate = gamepanel.getRealTileSize()/2;
                }
            }
            else if(state == 2){
                switch (direction){
                    case Direction.UP:
                        image = images.get("BokblinUp2");
                        break;
                    case Direction.DOWN:
                        image = images.get("BokblinDown2");
                        break;
                    case Direction.LEFT:
                        image = images.get("BokblinLeft2");
                        break;
                    default:
                        image = images.get("BokblinRight2");
                        break;
                }
                t = new Thread(() -> {
                    int ausfahren = 2;
                    int einfahren = 2;
                    int halten = 100;
                    try {
                        Thread.sleep(ausfahren);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    Bummerang bummerang = null;
                    switch (direction) {
                        case Direction.UP -> {
                            bummerang = new Bummerang(x, y-gamepanel.getRealTileSize()*2/3, direction, this, gamepanel);
                        }
                        case Direction.LEFT -> {
                            bummerang = new Bummerang(x-gamepanel.getRealTileSize()*2/3, y, direction, this, gamepanel);
                        }
                        case Direction.RIGHT -> {
                            bummerang = new Bummerang(x+gamepanel.getRealTileSize()*2/3, y, direction, this, gamepanel);
                        }
                        case Direction.DOWN -> {
                            bummerang = new Bummerang(x, y+gamepanel.getRealTileSize()*2/3, direction, this, gamepanel);
                        }
                        default -> bummerang = new Bummerang(x, y, direction, this, gamepanel);
                    }
                    if (hasBummerang) {
                        bummerang.setSpeed(5);
                        bummerang.setDamage(damage);
                        gamepanel.getTilemanager().getAktiveMap().addBummerang(bummerang);
                        gamepanel.playSound("wurf");
                        hasBummerang = false;
                    }
                    try {
                        Thread.sleep(halten + einfahren);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
                t.start();
                state = 3;
                statedauer = 0;

            }
            else if(state == 3){
                switch (direction){
                    case Direction.UP:
                        image = images.get("BokblinUp2");
                        break;
                    case Direction.DOWN:
                        image = images.get("BokblinDown2");
                        break;
                    case Direction.LEFT:
                        image = images.get("BokblinLeft2");
                        break;
                    default:
                        image = images.get("BokblinRight2");
                        break;
                }
                if(hasBummerang){
                    state = 4;
                    statedauer = 0;
                    nextstate = gamepanel.getRealTileSize()/2;
                }
            }
            else if(state == 4){
                Random random = new Random();
                int answer = random.nextInt(3 - 0 + 1) + 0;
                direction = switch (answer) {
                    case 0 -> Direction.DOWN;
                    case 1 -> Direction.UP;
                    case 2 -> Direction.LEFT;
                    default -> Direction.RIGHT;
                };
                Random random2 = new Random();
                int answer2 = random2.nextInt(3 - 1 + 1) + 1;
                nextstate = answer2 * gamepanel.getRealTileSize();
                statedauer = 0;
                switch (direction){
                    case Direction.UP:
                        image = images.get("BokblinUp");
                        break;
                    case Direction.DOWN:
                        image = images.get("BokblinDown");
                        break;
                    case Direction.LEFT:
                        image = images.get("BokblinLeft");
                        break;
                    default:
                        image = images.get("BokblinRight");
                        break;
                }
                state = 0;
            }
            else if(state == 9){
                deathanimation();
            }
            boolean treffer = gamepanel.getCollisionchecker().checkAllTilesForEnemy(this);
            if(invisible != 0 && invisible%3 == 0){
                if(image == images.get("BokblinUp"))image = images.get("BokblinUpd");
                else if(image == images.get("BokblinUp2"))image = images.get("BokblinUp2d");
                else if(image == images.get("BokblinDown"))image = images.get("BokblinDownd");
                else if(image == images.get("BokblinDown2"))image = images.get("BokblinDown2d");
                else if(image == images.get("BokblinRight"))image = images.get("BokblinRightd");
                else if(image == images.get("BokblinRight2"))image = images.get("BokblinRight2d");
                else if(image == images.get("BokblinLeft"))image = images.get("BokblinLeftd");
                else if(image == images.get("BokblinLeft2"))image = images.get("BokblinLeft2d");
            }
            if(invisible != 0)invisible--;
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
