package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

import zelda.type.game.GamePanel;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.BombCollectible;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.FireBall;
import zelda.type.game.items.HeartCollectible;
import zelda.type.game.items.RubinCollectible;
import zelda.type.game.tiles.MapReader;

public class Dragon extends Enemy{

    GamePanel gamepanel;
    int maxX;
    int minX;
    int fireTime;
    int maxFireTime;
    public Dragon(Collectible drop, GamePanel gamepanel, MapReader mr){
        super(12 * gamepanel.getRealTileSize(), 4*gamepanel.getRealTileSize(), drop, 2, 30, mr);
        this.gamepanel = gamepanel;
        setDefault();
    }

    public Dragon(GamePanel gamepanel, MapReader mr){
        super(12 * gamepanel.getRealTileSize(), 4*gamepanel.getRealTileSize(), null, 2, 30, mr);
        this.gamepanel = gamepanel;
        Random random = new Random();
        int answer = random.nextInt(4 - 0 + 1) + 0;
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
            default:
                c = null;
                break;
        }
        setDrop(c);
        setDefault();
    }

    public void setDefault(){
        images.put("Dragon1", mr.getImage("Dragon1"));
        images.put("Dragon2", mr.getImage("Dragon2"));
        images.put("DragonFire1", mr.getImage("DragonFire1"));
        images.put("DragonFire2", mr.getImage("DragonFire2"));
        images.put("Dragon1d", mr.getImage("Dragon1d"));
        images.put("Dragon2d", mr.getImage("Dragon2d"));
        images.put("DragonFire1d", mr.getImage("DragonFire1d"));
        images.put("DragonFire2d", mr.getImage("DragonFire2d"));
        image = images.get("Dragon1");
        nextstate = gamepanel.getRealTileSize();
        direction = Direction.LEFT;
        zone = new Rectangle(0+gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*2*3/4, gamepanel.getRealTileSize()*2);
        damagezone = new Rectangle(0+gamepanel.getRealTileSize()*1/4, 0, gamepanel.getRealTileSize()*2*3/4, gamepanel.getRealTileSize()*2);
        maxX = 12 * gamepanel.getRealTileSize();
        minX = (int)(8.5 * gamepanel.getRealTileSize());
        maxFireTime = 120;
        fireTime = maxFireTime;
        invisible = 0;
    }

    @Override
    public void update() {
        if(fireTime == 0){
            int px = gamepanel.getPlayer().getX() + (int) gamepanel.getPlayer().getZone().getX() + (int)(0.5*((gamepanel.getPlayer().getX() + (int) gamepanel.getPlayer().getZone().getX() + (int) gamepanel.getPlayer().getZone().getWidth() -(gamepanel.getPlayer().getX() + (int) gamepanel.getPlayer().getZone().getX()))));
            int py = gamepanel.getPlayer().getY() + (int) gamepanel.getPlayer().getZone().getY() + (int)(0.5*((gamepanel.getPlayer().getY() + (int) gamepanel.getPlayer().getZone().getY() + (int) gamepanel.getPlayer().getZone().getHeight() -(gamepanel.getPlayer().getY() + (int) gamepanel.getPlayer().getZone().getY()))));
            int bx = (int)((x+gamepanel.getRealTileSize()/2) + ((x+gamepanel.getRealTileSize()*1.5)-(x+gamepanel.getRealTileSize()/2)));
            int by = (int)((y+gamepanel.getRealTileSize()/4) + ((y+gamepanel.getRealTileSize()/4 + gamepanel.getRealTileSize())-(y+gamepanel.getRealTileSize()/4)));

            double deltaX = (px-bx);
            double deltaY = (py-by);
            double l = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
            double ndeltaX = deltaX/l;
            double ndeltaY = deltaY/l;
            gamepanel.getTilemanager().getAktiveMap().addFireball(new FireBall((int)(x+gamepanel.getRealTileSize()/2), (int)(y+gamepanel.getRealTileSize()/4), ndeltaX, ndeltaY, gamepanel));
            deltaX = (px-bx);
            deltaY = (py-by-2*gamepanel.getRealTileSize());
            l = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
            ndeltaX = deltaX/l;
            ndeltaY = deltaY/l;
            gamepanel.getTilemanager().getAktiveMap().addFireball(new FireBall((int)(x+gamepanel.getRealTileSize()/2), (int)(y+gamepanel.getRealTileSize()/4), ndeltaX, ndeltaY, gamepanel));
            deltaX = (px-bx);
            deltaY = (py-by+2*gamepanel.getRealTileSize());
            l = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
            ndeltaX = deltaX/l;
            ndeltaY = deltaY/l;
            gamepanel.getTilemanager().getAktiveMap().addFireball(new FireBall((int)(x+gamepanel.getRealTileSize()/2), (int)(y+gamepanel.getRealTileSize()/4), ndeltaX, ndeltaY, gamepanel));
            gamepanel.playSound("schussBoss");
            fireTime = maxFireTime;
        }
        if(statedauer%12 == 0){
            if(fireTime <= 10 || fireTime >= maxFireTime-10){
                if(image == images.get("Dragon1") || image == images.get("DragonFire1") || image == images.get("DragonFire1d") || image == images.get("Dragon1d")){
                    image = images.get("DragonFire2");
                }
                else{
                    image = images.get("DragonFire1");
                }
            }
            else{
                if(image == images.get("Dragon1") || image == images.get("DragonFire1") || image == images.get("DragonFire1d") || image == images.get("Dragon1d")){
                    image = images.get("Dragon2");
                }
                else{
                    image = images.get("Dragon1");
                }
            }
        }
        if(invisible != 0 && statedauer%4 == 0){
            if(image == images.get("Dragon1"))image = images.get("Dragon1d");
            else if(image == images.get("Dragon2"))image = images.get("Dragon2d");
            else if(image == images.get("DragonFire1"))image = images.get("DragonFire1d");
            else if(image == images.get("DragonFire2"))image = images.get("DragonFire2d");
            else if(image == images.get("Dragon1d"))image = images.get("Dragon1");
            else if(image == images.get("Dragon2d"))image = images.get("Dragon2");
            else if(image == images.get("DragonFire1d"))image = images.get("DragonFire1");
            else if(image == images.get("DragonFire2d"))image = images.get("DragonFire2");
        }
        fireTime--;
        statedauer++;
        if(state == 9){
            deathanimation();
        }
        else{
            if(direction == Direction.RIGHT){
                x++;
            }
            else if(direction == Direction.LEFT){
                x--;
            }
        }
        if(statedauer == nextstate){
            if(direction == Direction.LEFT){
                direction = Direction.RIGHT;
            }
            else if(direction == Direction.RIGHT){
                direction = Direction.LEFT;
            }
            statedauer = 0;
            Random random = new Random();
            int answer = random.nextInt(300 - 20 + 1) + 20;
            nextstate = answer;
        }
        else if(x >= maxX){
            direction = Direction.LEFT;
        }
        else if(minX >= x) {
            direction = Direction.RIGHT;
        }
        if(invisible > 0){
            invisible--;
        }
        gamepanel.getCollisionchecker().checkAllTilesForEnemy(this);

    }

    @Override
    public void draw(Graphics2D g2) {
        if(state != 10){
            g2.drawImage(image, x, y, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2, null);
            g2.setColor(new Color(255, 0, 0));
            if(gamepanel.isZoneanzeigen()) g2.fillRect(x + (int)damagezone.getX(), y + (int)damagezone.getY(), (int)damagezone.getWidth(), (int)damagezone.getHeight());
            g2.setColor(new Color(50, 50, 50));
        }
    }
    
}
