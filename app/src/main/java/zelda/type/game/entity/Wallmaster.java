package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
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

public class Wallmaster extends Enemy{

    Direction direction;
    Direction firstDirection;
    int ursprung;
    GamePanel gamepanel;
    String picturename;
    public Wallmaster(int x, int y, Collectible drop, GamePanel gamepanel, Direction direction, MapReader mr){
        super(x, y, drop, 1, 2, mr);
        this.gamepanel = gamepanel;
        this.firstDirection = direction;
        this.direction = firstDirection;
        setDefault();
    }

    public Wallmaster(int x, int y, GamePanel gamepanel, Direction direction, MapReader mr){
        super(x, y, null, 1, 2, mr);
        this.gamepanel = gamepanel;
        this.firstDirection = direction;
        this.direction = firstDirection;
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
            images.put("Wallmaster1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Wallmaster.png")));
            images.put("Wallmaster2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Wallmaster2.png")));
            image = images.get("Wallmaster1");
            picturename = "Wallmaster1";
            nextstate = gamepanel.getRealTileSize();
            zone = new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
            damagezone = new Rectangle(0 + gamepanel.getRealTileSize()*1/4, 0 + gamepanel.getRealTileSize()*1/4, gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize()*1/2);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if(firstDirection == Direction.UP || firstDirection == Direction.DOWN){
            ursprung = y;
        }
        else{
            ursprung = x;
        }
        direction = firstDirection;
        state = 1;
    }

    @Override
    public void update() {
        if(stunned == 0){
            statedauer++;
            if (state == 1) {
                switch (direction){
                    case Direction.LEFT:
                        x--;
                        x--;
                        break;
                    case Direction.RIGHT:
                        //System.out.println("Position: " + x + " : " + y);
                        x++;
                        x++;
                        break;
                    case Direction.UP:
                        y--;
                        y--;
                        break;
                    default:
                        y++;
                        y++;
                        break;
                }
                if(firstDirection == Direction.UP || firstDirection == Direction.DOWN){
                    if(y == gamepanel.getPlayer().getY() && state != 9 && state != 10){
                        Random random = new Random();
                        int answer = random.nextInt(1 - 0 + 1) + 0;
                        direction = switch (answer) {
                            case 0 -> Direction.LEFT;
                            default -> Direction.RIGHT;
                        };
                        statedauer = 0;
                        state = 2;
                        nextstate = 3*gamepanel.getRealTileSize();
                    }
                }
                else{
                    if(x == gamepanel.getPlayer().getX() && state != 9 && state != 10){
                        Random random = new Random();
                        int answer = random.nextInt(1 - 0 + 1) + 0;
                        direction = switch (answer) {
                            case 0 -> Direction.UP;
                            default -> Direction.DOWN;
                        };
                        statedauer = 0;
                        state = 2;
                        nextstate = 3*gamepanel.getRealTileSize();
                    }
                }
                if((x > gamepanel.getMaxScreenSizeX() && firstDirection == Direction.RIGHT) || (y > gamepanel.getMaxScreenSizeY() && firstDirection == Direction.DOWN) || (x < -gamepanel.getRealTileSize() && firstDirection == Direction.LEFT) || (y < -gamepanel.getRealTileSize()) && firstDirection == Direction.UP){
                        System.out.println("Zu weit");
                        if(firstDirection == Direction.UP || firstDirection == Direction.DOWN){
                            y = ursprung;
                            Random random = new Random();
                            int max = gamepanel.getMaxScreenSizeX()-3*gamepanel.getRealTileSize();
                            int min = 0+gamepanel.getRealTileSize()*2;
                            int answer = random.nextInt(max - min + 1) + min;
                            x = answer;
                        }
                        else{
                            x = ursprung;
                            Random random = new Random();
                            int max = gamepanel.getMaxScreenSizeY()-3*gamepanel.getRealTileSize();
                            int min = 0+gamepanel.getRealTileSize()*2;
                            int answer = random.nextInt(max - min + 1) + min;
                            y = answer;
                        }
                        direction = firstDirection;
                        state = 1;
                    }
            }
            else if(state == 2){
                switch (direction){
                    case Direction.LEFT:
                        x--;
                        x--;
                        break;
                    case Direction.RIGHT:
                        x++;
                        x++;
                        break;
                    case Direction.UP:
                        y--;
                        y--;
                        break;
                    default:
                        y++;
                        y++;
                        break;
                }
                if(statedauer >= nextstate){
                    switch (firstDirection){
                        case Direction.LEFT:
                            direction = Direction.RIGHT;
                            break;
                        case Direction.RIGHT:
                            direction = Direction.LEFT;
                            break;
                        case Direction.UP:
                            direction = Direction.DOWN;
                            break;
                        default:
                            direction = Direction.UP;
                            break;
                    }
                    state = 3;
                }
            }
            else if(state == 3){
                switch (direction){
                    case Direction.LEFT:
                        x--;
                        x--;
                        break;
                    case Direction.RIGHT:
                        x++;
                        x++;
                        break;
                    case Direction.UP:
                        y--;
                        y--;
                        break;
                    default:
                        y++;
                        y++;
                        break;
                }
                if(x > gamepanel.getMaxScreenSizeX() || y > gamepanel.getMaxScreenSizeY() || x < -gamepanel.getRealTileSize() || y < -gamepanel.getRealTileSize()){
                    if(firstDirection == Direction.UP || firstDirection == Direction.DOWN){
                        y = ursprung;
                        Random random = new Random();
                        int max = gamepanel.getMaxScreenSizeX()-3*gamepanel.getRealTileSize();
                        int min = 0+gamepanel.getRealTileSize()*2;
                        int answer = random.nextInt(max - min + 1) + min;
                        x = answer;
                    }
                    else{
                        x = ursprung;
                        Random random = new Random();
                        int max = gamepanel.getMaxScreenSizeY()-3*gamepanel.getRealTileSize();
                        int min = 0+gamepanel.getRealTileSize()*2;
                        int answer = random.nextInt(max - min + 1) + min;
                        y = answer;
                    }
                    direction = firstDirection;
                    state = 1;
                }
            }
            else if(state == 9){
                deathanimation();
            }
            if(state < 5 && statedauer%12 == 0){
                if(picturename.equals("Wallmaster1")){
                    picturename = "Wallmaster2";
                }
                else{
                    picturename = "Wallmaster1";
                }
                switch (firstDirection){
                    case Direction.UP:
                        rotate(0, images.get(picturename));
                    case Direction.DOWN:
                        rotate(180, images.get(picturename));
                        break;
                    case Direction.LEFT:
                        rotate(180+90, images.get(picturename));
                        break;
                    case Direction.RIGHT:
                        rotate(90, images.get(picturename));
                        break;
                    
                }
            }
        }
        else{
            stunned--;
        }
        gamepanel.getCollisionchecker().checkAllTilesForEnemy(this);

    }

    public void rotate(int degree, BufferedImage name){
        try {
            this.image = name;
        } catch (Exception e) {
            e.printStackTrace(); 
        }
        double rads = Math.toRadians(degree);
        AffineTransform tx = new AffineTransform();
        tx.rotate(rads, image.getWidth()/2, image.getHeight()/2);
        AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
        image = op.filter(image, null);
    }

    public void reset(){
        if(firstDirection == Direction.UP || firstDirection == Direction.DOWN){
            y = ursprung;
            Random random = new Random();
            int max = gamepanel.getMaxScreenSizeX()-3*gamepanel.getRealTileSize();
            int min = 0+gamepanel.getRealTileSize()*2;
            int answer = random.nextInt(max - min + 1) + min;
            x = answer;
        }
        else{
            x = ursprung;
            Random random = new Random();
            int max = gamepanel.getMaxScreenSizeY()-3*gamepanel.getRealTileSize();
            int min = 0+gamepanel.getRealTileSize()*2;
            int answer = random.nextInt(max - min + 1) + min;
            y = answer;
        }
        direction = firstDirection;
        state = 1;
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
