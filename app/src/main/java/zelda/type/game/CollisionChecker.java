package zelda.type.game;

import java.awt.Rectangle;
import java.util.ArrayList;

import zelda.type.game.entity.Bat;
import zelda.type.game.entity.Dragon;
import zelda.type.game.entity.Enemy;
import zelda.type.game.entity.Entity;
import zelda.type.game.entity.Flame;
import zelda.type.game.entity.NPC;
import zelda.type.game.entity.Player;
import zelda.type.game.entity.Slime;
import zelda.type.game.entity.Spike;
import zelda.type.game.entity.Wallmaster;
import zelda.type.game.enums.Collision;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.Arrow;
import zelda.type.game.items.Bomb;
import zelda.type.game.items.Bummerang;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.FireBall;
import zelda.type.game.items.Sword;
import zelda.type.game.roomobjects.Block;
import zelda.type.game.roomobjects.BombDoor;
import zelda.type.game.roomobjects.Door;
import zelda.type.game.roomobjects.KeyDoor;
import zelda.type.game.roomobjects.SwitchDoor;
import zelda.type.game.tiles.DungeonMap2;
import zelda.type.game.tiles.Entrance;
import zelda.type.game.tiles.Tile;

public class CollisionChecker {
    GamePanel gamepanel;
    public CollisionChecker(GamePanel gamepanel){
        this.gamepanel = gamepanel;
    }

    public boolean checkAllTiles(Entity en){
        boolean on = false;
        int i = 0;
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        ArrayList<Tile> puffer = new ArrayList<>();
        for(Rectangle r : m.getWalls()){
            checkTile(en, r, 0,0, i);
        }
        for(Tile[] ts : m.getTiles()){
            for(Tile t : ts){
                if(t.getCollision() == Collision.WALL){
                    boolean nowon = checkTile(en, t.getZone(), t.getX(), t.getY(), i);
                    if(nowon){
                        puffer.add(t);
                    }
                }
            }
        }
        if(m.getDoors() != null){
            for(Door d : m.getDoors()){
                if(d.isLocked()){
                    boolean nowon;
                    if(d instanceof SwitchDoor){
                        nowon = checkDoor(en, d);
                    }
                    else{
                        nowon = checkDoor(en, d);
                    }
                    if(nowon){
                        System.out.println("Kollision mit Door");
                        if(en instanceof Player p){
                            if(d instanceof SwitchDoor || d instanceof KeyDoor || d instanceof BombDoor){
                                boolean o = d.checkOpen(p, gamepanel);
                                if(o){
                                    System.out.println("Open gate");
                                }
                                else{
                                    System.out.println("NOT open gate");
                                }
                            }
                        }
                    }
                }
                else{
                    checkTile(en, d.getOpenzone1(), d.getX(), d.getY(), 0);
                    checkTile(en, d.getOpenzone2(), d.getX(), d.getY(),0);
                }
            }
        }
        for(Tile t : puffer){
            pufferEinloesen(en, t.getZone(), t.getX(), t.getY());
        }
        return on;
    }

    public boolean checkArrow(Arrow arr){
        ArrayList<Enemy> death = new ArrayList<>();
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        boolean allgTreffer = false;
        Rectangle echteZone = new Rectangle((int)(arr.getX() + arr.getZone().getX()), (int)(arr.getY() + arr.getZone().getY()), (int)(arr.getZone().getWidth()), (int)(arr.getZone().getHeight()));
        for (Enemy e : m.getEnemies()) {
            boolean treffer;
            Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getDamagezone().getX()), (int)(e.getY() + e.getDamagezone().getY()), (int)(e.getDamagezone().getWidth()), (int)(e.getDamagezone().getHeight()));
            treffer = check2Rectangle(echteZone, echteDamageZone);
            //System.out.println("Checke Enemy treffer:" + treffer);
            System.out.println("Invisible: " + e.getInvisible());
            if(treffer && e.getState() != 9 && e.getState() != 10 && e.getInvisible() == 0){
                allgTreffer = true;
                System.out.println("treffer!!" + e.getHealth());
                e.setHealth(e.getHealth()-arr.getDamage());
                if(e instanceof Slime){
                    gamepanel.playSound("enemydamage2");
                }
                else if(e instanceof Bat){
                    gamepanel.playSound("enemydamage2");
                }
                else{
                    gamepanel.playSound("enemydamage1");
                }
                e.setInvisible(20);
                e.setStunned(0);
                if(!(e instanceof Dragon)){
                    radialThrowback(e, e.getDamagezone(), arr.getX(), arr.getY(),  arr.getZone());
                }
                if(e.getHealth() <= 0){
                    System.out.println("enemy deatgh!!");
                    death.add(e);
                }
            }
        }
        for(Enemy e : death){
            e.setStatedauer(0);
            e.setState(9);
        }
        if(allgTreffer){
            return true;
        }
        for(Rectangle r : m.getWalls()){
            boolean treffer = check2Rectangle(echteZone, r);
            if(treffer){
                System.out.println("wall");
                return true;
            }
        }
        for(Tile[] ts : m.getTiles()){
            for(Tile t : ts){
                if(t.getImage() != gamepanel.getTilemanager().getMr().getTile("Wasser").getImage() && t.getCollision() == Collision.WALL){
                    Rectangle echteDamageZone = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
                    boolean treffer = check2Rectangle(echteZone, echteDamageZone);
                    if(treffer){
                        System.out.println("tile");
                        return true;
                    }
                }
            }
        }
        if(m.getDoors() != null){
            for(Door t : m.getDoors()){
                Rectangle echteDamageZone = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
                boolean treffer = check2Rectangle(echteZone, echteDamageZone);
                if(treffer)return true;
            }
        }
        for(Block t : m.getBlocks()){
            Rectangle echteDamageZone = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
            boolean treffer = check2Rectangle(echteZone, echteDamageZone);
            if(treffer)return true;
        }
        return false;
    }
    public boolean checkFireBall(FireBall arr){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        Rectangle echteZone = new Rectangle((int)(arr.getX() + arr.getZone().getX()), (int)(arr.getY() + arr.getZone().getY()), (int)(arr.getZone().getWidth()), (int)(arr.getZone().getHeight()));
        Rectangle echteDamageZone = new Rectangle((int)(gamepanel.getPlayer().getX() + gamepanel.getPlayer().getZone().getX()), (int)(gamepanel.getPlayer().getY() + gamepanel.getPlayer().getZone().getY()), (int)(gamepanel.getPlayer().getZone().getWidth()), (int)(gamepanel.getPlayer().getZone().getHeight()));
        boolean treffer = check2Rectangle(echteZone, echteDamageZone);
        if(treffer && gamepanel.getPlayer().getInvisible() == 0){
            gamepanel.getPlayer().removeHeart(arr.getDamage());
            gamepanel.getPlayer().setInvisible(30);
            for(int i = 0; i < 8; i++){
                gamepanel.getPlayer().setX(gamepanel.getPlayer().getX() - (int)(0.2*gamepanel.getRealTileSize()));
                gamepanel.getCollisionchecker().checkAllTiles(gamepanel.getPlayer());
                gamepanel.getCollisionchecker().checkAllBlocks(gamepanel.getPlayer());
            }
            Thread t = gamepanel.getPlayer().getT();
            if(t.isAlive()) t.interrupt();
            gamepanel.getPlayer().setAttacking(false);
            gamepanel.getPlayer().setBombing(false);
            gamepanel.getPlayer().setArrow(false);
            gamepanel.getPlayer().setBummerang(false);
        }
        for(Tile[] ts : m.getTiles()){
            for(Tile t : ts){
                if(t.getImage() != gamepanel.getTilemanager().getMr().getTile("Wasser").getImage()){
                    Rectangle echteDamageZone2 = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
                    boolean treffer2 = check2Rectangle(echteZone, echteDamageZone2);
                    if((gamepanel.getTilemanager().getAllmaps().get(18) != gamepanel.getTilemanager().getAktiveMap()) && treffer2){
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean checkBummerang(Bummerang arr){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        Rectangle echteZone = new Rectangle((int)(arr.getX() + arr.getZone().getX()), (int)(arr.getY() + arr.getZone().getY()), (int)(arr.getZone().getWidth()), (int)(arr.getZone().getHeight()));
        boolean allgTreffer = false;
        if(arr.getTarget() instanceof Player){
            ArrayList<Enemy> death = new ArrayList<>();
            for (Enemy e : m.getEnemies()) {
                Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getDamagezone().getX()), (int)(e.getY() + e.getDamagezone().getY()), (int)(e.getDamagezone().getWidth()), (int)(e.getDamagezone().getHeight()));
                boolean treffer = check2Rectangle(echteZone, echteDamageZone);
                System.out.println("Checke Enemy treffer:" + treffer);
                if(treffer && e.getState() != 9 && e.getState() != 10 && e.getInvisible() == 0){
                    allgTreffer = true;
                    System.out.println("treffer!!" + e.getHealth());
                    if(e instanceof Bat){
                        e.setHealth(0);
                        if(e instanceof Slime){
                            gamepanel.playSound("enemydamage2");
                        }
                        else if(e instanceof Bat){
                            gamepanel.playSound("enemydamage2");
                        }
                        else{
                            gamepanel.playSound("enemydamage1");
                        }
                        if(e.getHealth() <= 0){
                            System.out.println("enemy deatgh!!");
                            death.add(e);
                        }
                    }
                    else{
                    e.setStunned(250);
                    gamepanel.playSound("stunned");
                    }
                }
            }
            for(Enemy e : death){
                e.setStatedauer(0);
                e.setState(9);
            }
        }
        else{
            Rectangle echteDamageZone = new Rectangle((int)(gamepanel.getPlayer().getX() + gamepanel.getPlayer().getZone().getX()), (int)(gamepanel.getPlayer().getY() + gamepanel.getPlayer().getZone().getY()), (int)(gamepanel.getPlayer().getZone().getWidth()), (int)(gamepanel.getPlayer().getZone().getHeight()));
            boolean treffer = check2Rectangle(echteZone, echteDamageZone);
            if(treffer && gamepanel.getPlayer().getInvisible() == 0){
                allgTreffer = true;
                gamepanel.getPlayer().removeHeart(arr.getDamage());
                gamepanel.getPlayer().setInvisible(30);
                for(int i = 0; i < 8; i++){
                    switch (arr.getDirection()) {
                        case Direction.UP:
                            gamepanel.getPlayer().setY(gamepanel.getPlayer().getY() - (int)(0.2*gamepanel.getRealTileSize()));
                            break;
                        case Direction.DOWN:
                            gamepanel.getPlayer().setY(gamepanel.getPlayer().getY() + (int)(0.2*gamepanel.getRealTileSize()));
                            break;
                        case Direction.LEFT:
                            gamepanel.getPlayer().setX(gamepanel.getPlayer().getX() - (int)(0.2*gamepanel.getRealTileSize()));
                            break;
                        default:
                            gamepanel.getPlayer().setX(gamepanel.getPlayer().getX() + (int)(0.2*gamepanel.getRealTileSize()));
                    }
                    gamepanel.getCollisionchecker().checkAllTiles(gamepanel.getPlayer());
                    gamepanel.getCollisionchecker().checkAllBlocks(gamepanel.getPlayer());
                }
                Thread t = gamepanel.getPlayer().getT();
                if(t.isAlive()) t.interrupt();
                gamepanel.getPlayer().setAttacking(false);
                gamepanel.getPlayer().setBombing(false);
                gamepanel.getPlayer().setArrow(false);
                gamepanel.getPlayer().setBummerang(false);

            }
        }
        if(allgTreffer){
            return true;
        }
        for(Tile[] ts : m.getTiles()){
            for(Tile t : ts){
                if(t.getImage() != gamepanel.getTilemanager().getMr().getTile("Wasser").getImage() && t.getCollision() == Collision.WALL){
                    Rectangle echteDamageZone = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
                    boolean treffer = check2Rectangle(echteZone, echteDamageZone);
                    if((gamepanel.getTilemanager().getAllmaps().get(18) != gamepanel.getTilemanager().getAktiveMap()) && treffer){
                        return true;
                    }
                }
            }
        }
        if(m.getDoors() != null){
            for(Door t : m.getDoors()){
                Rectangle echteDamageZone = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
                boolean treffer = check2Rectangle(echteZone, echteDamageZone);
                if(treffer)return true;
            }
        }
        for(Block t : m.getBlocks()){
            Rectangle echteDamageZone = new Rectangle((int)(t.getX() + t.getZone().getX()), (int)(t.getY() + t.getZone().getY()), (int)(t.getZone().getWidth()), (int)(t.getZone().getHeight()));
            boolean treffer = check2Rectangle(echteZone, echteDamageZone);
            if(treffer)return true;
        }
        return false;
    }

    public boolean checkDoor(Entity en, Door d){
        int realTXMin = d.getX() + (int) d.getZone().getX();
        int realTXMax = d.getX() + (int) d.getZone().getX() + (int) d.getZone().getWidth();
        int realTYMin = d.getY() + (int) d.getZone().getY();
        int realTYMax = d.getY() + (int) d.getZone().getY() + (int) d.getZone().getHeight();

        Rectangle echteZone = new Rectangle((int)(en.getX() + en.getZone().getX()), (int)(en.getY() + en.getZone().getY()), (int)(en.getZone().getWidth()), (int)(en.getZone().getHeight()));
        Rectangle echteDoor = new Rectangle((int)(d.getX() + d.getZone().getX()), (int)(d.getY() + d.getZone().getY()), (int)(d.getZone().getWidth()), (int)(d.getZone().getHeight()));

        boolean on = check2Rectangle(echteZone, echteDoor);
        if(on){
            switch (d.getAusrichtung()){
                case Direction.UP :
                    en.setY(realTYMax - (int)en.getZone().getY());
                    break;
                case Direction.DOWN :
                    en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
                    break;
                case Direction.LEFT :
                    en.setX(realTXMax - (int)en.getZone().getX());
                    break;
                case Direction.RIGHT :
                    en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
                    break;

            }
        }
        return on;
    }

    public boolean checkAllBlocks(Entity en){
        boolean on = false;
        int i = 0;
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        ArrayList<Block> puffer = new ArrayList<>();
        for(Block b : m.getBlocks()){
            boolean verschoben = false;
            if(b.isMovable()){
                verschoben = checkBlock(en, b);
                if(verschoben){
                    System.out.println("Block wird verschoben");
                }
            }
            boolean nowon = checkTile(en, b.getZone(), b.getX(), b.getY(), i);
            if(nowon){
                puffer.add(b);
            }
        }
        for(Block b : puffer){
            pufferEinloesen(en, b.getZone(), b.getX(), b.getY());
        }
        for(NPC b : m.getNpcs()){
            checkTile(en, b.getZone(), b.getX(), b.getY(), i);
        }
        return on;
    }

    public boolean checkBlock(Entity en, Block b){
        int realEXMin = en.getX() + (int) en.getZone().getX();
        int realEYMin = en.getY() + (int) en.getZone().getY();
        int realEXMax = en.getX() + (int) en.getZone().getX() + (int) en.getZone().getWidth();
        int realEYMax = en.getY() + (int) en.getZone().getY() + (int) en.getZone().getHeight();
        int EXM = realEXMin + (realEXMax - realEXMin)/2;
        int EYM = realEYMin + (realEYMax - realEYMin)/2;
        int realTXMin = b.getX() + (int) b.getZone().getX();
        int realTXMax = b.getX() + (int) b.getZone().getX() + (int) b.getZone().getWidth();
        int realTYMin = b.getY() + (int) b.getZone().getY();
        int realTYMax = b.getY() + (int) b.getZone().getY() + (int) b.getZone().getHeight();

        if(null != b.getDirection())switch (b.getDirection()) {
            case DOWN -> {
                if(EXM > realTXMin && EXM < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
                    b.setWiderstand(b.getWiderstand()-1);
                }   
                if(b.getWiderstand() < 0){
                    b.setMovable(false);
                    Thread moveBlock = new Thread(() -> {
                        int ziel = b.getY() + gamepanel.getRealTileSize();
                        int anfang = b.getY();
                        int i = 0;
                        gamepanel.playSound("mysterySolved");
                        while(!(b.getY() == ziel || b.getY() == ziel-1 || b.getY() == ziel+1)){
                            b.setY(anfang + (int)(48/(1 + Math.exp(-0.1*(i-24)))));
                            i++;
                            try {
                                Thread.sleep(7);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        b.setY(ziel);
                    });
                    moveBlock.start();
                    return true;
                }
            }
            case LEFT -> {
                if(EYM > realTYMin && EYM < realTYMax && realEXMin > realTXMin && realEXMin < realTXMax){
                    b.setWiderstand(b.getWiderstand()-1);
                }   
                if(b.getWiderstand() < 0){
                    b.setMovable(false);
                    Thread moveBlock = new Thread(() -> {
                        int ziel = b.getX() - gamepanel.getRealTileSize();
                        int anfang = b.getX();
                        int i = 0;
                        gamepanel.playSound("mysterySolved");
                        while(!(b.getX() == ziel || b.getX() == ziel-1 || b.getX() == ziel+1)){
                            b.setX(anfang - (int)(48/(1 + Math.exp(-0.1*(i-24)))));
                            i++;
                            try {
                                Thread.sleep(7);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        b.setX(ziel);
                    });
                    moveBlock.start();
                    return true;
                }
            }
            case RIGHT -> {
                if(EYM > realTYMin && EYM < realTYMax && realEXMax > realTXMin && realEXMax < realTXMax){
                    b.setWiderstand(b.getWiderstand()-1);
                    System.out.println("Widerstand geht runter");
                }   
                if(b.getWiderstand() < 0){
                    b.setMovable(false);
                    Thread moveBlock = new Thread(() -> {
                        int ziel = b.getX() + gamepanel.getRealTileSize();
                        int anfang = b.getX();
                        int i = 0;
                        gamepanel.playSound("mysterySolved");
                        while(!(b.getX() == ziel || b.getX() == ziel-1 || b.getX() == ziel+1)){
                            b.setX(anfang + (int)(48/(1 + Math.exp(-0.1*(i-24)))));
                            System.out.println("Block ist bei " + b.getX() + " von " + ziel);
                            i++;
                            try {
                                Thread.sleep(7);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        b.setX(ziel);
                    });
                    moveBlock.start();
                    return true;
                }
            }
            case UP -> {
                if(EXM > realTXMin && EXM < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
                    b.setWiderstand(b.getWiderstand()-1);
                    System.out.println("Widerstand geht runter");
                }   
                if(b.getWiderstand() < 0){
                    b.setMovable(false);
                    Thread moveBlock = new Thread(() -> {
                        int ziel = b.getY() - gamepanel.getRealTileSize();
                        int anfang = b.getY();
                        int i = 0;
                        gamepanel.playSound("mysterySolved");
                        while(!(b.getY() == ziel || b.getY() == ziel-1 || b.getY() == ziel+1)){
                            b.setY(anfang - (int)(48/(1 + Math.exp(-0.1*(i-24)))));
                            System.out.println("Block ist bei " + b.getY() + " von " + ziel);
                            i++;
                            try {
                                Thread.sleep(7);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        b.setY(ziel);
                    });
                    moveBlock.start();
                    return true;
                }
            }
            default -> {
            }
        }
        return false;
    }

    public int checkAllEntrances(Entity en){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        for(Entrance e : m.getEntrances()){
            int ziel = checkEntrance(en, e);
            if(ziel != 0){
                return ziel;
            }
        }
        return 0;
    }

    public int checkEntrance(Entity en, Entrance e){
        int realEX = (int)((en.getX() + en.getZone().getX()) + ((en.getX() + en.getZone().getX()+en.getZone().getWidth())-(en.getX() + en.getZone().getX()))/2);
        int realEY = (int)((en.getY() + en.getZone().getY()) + ((en.getY() + en.getZone().getY()+en.getZone().getHeight())-(en.getY() + en.getZone().getY()))/2);
        if(realEX > e.getX()+e.getZone().getX() && realEX < e.getX()+e.getZone().getX()+e.getZone().getWidth() && realEY > e.getY()+e.getZone().getY() && realEY < e.getY()+e.getZone().getY()+e.getZone().getHeight()){
            return e.getDungeonMapNumber();
        }
        return 0;
    }

    public int checkAllItems(Player en){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        ArrayList<Collectible> remove = new ArrayList<> ();
        for(Collectible e : m.getItems()){
            boolean ziel = checkItem(en, e);
            if(ziel){
                System.out.println("addvalue");
                e.addValue(en);
                remove.add(e);
            }
        }
        for(Collectible e : remove){
            m.removeItem(e);
        }
        return 0;
    }

    public boolean checkItem(Player en, Collectible e){
        int realEX = en.getX() + gamepanel.getRealTileSize()/2;
        int realEY = en.getY() + gamepanel.getRealTileSize()/2;
        if(realEX > e.getX()+e.getZone().getX() && realEX < e.getX()+e.getZone().getX()+e.getZone().getWidth() && realEY > e.getY()+e.getZone().getY() && realEY < e.getY()+e.getZone().getY()+e.getZone().getHeight()){
            System.out.println("Item detected");
            return true;
        }
        return false;
    }
    public boolean checkSwordItem(Sword en, Collectible e){
        int realEX = en.getX() + gamepanel.getRealTileSize()/2;
        int realEY = en.getY() + gamepanel.getRealTileSize()/2;
        if(realEX > e.getX()+e.getZone().getX() && realEX < e.getX()+e.getZone().getX()+e.getZone().getWidth() && realEY > e.getY()+e.getZone().getY() && realEY < e.getY()+e.getZone().getY()+e.getZone().getHeight()){
            System.out.println("Item detected");
            return true;
        }
        return false;
    }

    private void pufferEinloesen(Entity en, Rectangle rec, int x, int y){
        int realEXMin = en.getX() + (int) en.getZone().getX();
        int realEXMax = en.getX() + (int) en.getZone().getX() + (int) en.getZone().getWidth();
        int realEYMin = en.getY() + (int) en.getZone().getY();
        int realEYMax = en.getY() + (int) en.getZone().getY() + (int) en.getZone().getHeight();
        int realTXMin = x + (int) rec.getX();
        int realTXMax = x + (int) rec.getX() + (int) rec.getWidth();
        int realTYMin = y + (int) rec.getY();
        int realTYMax = y + (int) rec.getY() + (int) rec.getHeight();

        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //System.out.println("Puffer darf eingelöst werden");
            if((realTYMax - realEYMin) < (realTXMax - realEXMin)){
                en.setY(realTYMax - (int)en.getZone().getY());
            }
            else{
                en.setX(realTXMax - (int)en.getZone().getX());
            }
        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            if((realEYMax - realTYMin) < (realEXMax - realTXMin)){
                en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
            }
            else{
                en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
            }

        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            if((realTYMax - realEYMin) < (realEXMax - realTXMin)){
                en.setY(realTYMax - (int)en.getZone().getY());
            }
            else{
                en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
            }

        }
        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            if((realEYMax - realTYMin) <= (realTXMax - realEXMin)){
                en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
            }
            else{
                en.setX(realTXMax - (int)en.getZone().getX());
            }

        }
    }

    public boolean checkTile(Entity en, Rectangle rec, int x, int y, int i){
        int realEXMin = en.getX() + (int) en.getZone().getX();
        int realEXMax = en.getX() + (int) en.getZone().getX() + (int) en.getZone().getWidth();
        int realEYMin = en.getY() + (int) en.getZone().getY();
        int realEYMax = en.getY() + (int) en.getZone().getY() + (int) en.getZone().getHeight();

        int realTXMin = x + (int) rec.getX();
        int realTXMax = x + (int) rec.getX() + (int) rec.getWidth();
        int realTYMin = y + (int) rec.getY();
        int realTYMax = y + (int) rec.getY() + (int) rec.getHeight();

        if((realEXMin+0.5*(realEXMax-realEXMin)) > realTXMin && (realEXMin+0.5*(realEXMax-realEXMin)) < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            //System.out.println("Detected unten bei " + i);
            en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
            return false;
        }
        if((realEXMin+0.5*(realEXMax-realEXMin)) > realTXMin && (realEXMin+0.5*(realEXMax-realEXMin)) < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //System.out.println("Detected oben bei " + i);
            en.setY(realTYMax - (int)en.getZone().getY());
            return false;
        }
        if(realEXMin > realTXMin && realEXMin < realTXMax && (realEYMin+0.5*(realEYMax-realEYMin)) > realTYMin && (realEYMin+0.5*(realEYMax-realEYMin)) < realTYMax) {
            //System.out.println("Detected links bei " + i);
            en.setX(realTXMax - (int)en.getZone().getX());
            return false;
        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && (realEYMin+0.5*(realEYMax-realEYMin)) > realTYMin && (realEYMin+0.5*(realEYMax-realEYMin)) < realTYMax) {
            //System.out.println("Detected rechts bei " + i);
            en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
            return false;
        }


        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //obenlinks = true;
            //System.out.println("Detected obenlinks bei " + i);
            return true;
        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            //untenrechts = true;
            //System.out.println("Detected untenrechts bei " + i);
            return true;

        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //obenrechts = true;
            //System.out.println("Detected obenrechts bei " + i);
            return true;

        }
        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            //untenlinks = true;
            //System.out.println("Detected untenlinks bei " + i);
            return true;

        }
        return false;
    }

    public boolean checkAllTilesForEnemy(Enemy e){
        boolean min1treffer = false;
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        int i = 0;
        ArrayList<Tile> puffer = new ArrayList<>();
        int exa = e.getX();
        int eya = e.getY();
        if (e == null) {
            
        }
        else{
            if(e instanceof Bat b){
                if(e.getX() + (int) e.getZone().getX() < b.getMinX()){
                    e.setX(b.getMinX());
                    min1treffer = true;
                }
                if(e.getY() + (int) e.getZone().getY() < b.getMinY()){
                    e.setY(b.getMinY());
                    min1treffer = true;
                }
                if(e.getX() + (int) e.getZone().getX() > b.getMaxX()){
                    e.setX(b.getMaxX());
                    min1treffer = true;
                }
                if(e.getY() + (int) e.getZone().getY() > b.getMaxY()){
                    e.setY(b.getMaxY());
                    min1treffer = true;
                }
            }
            else if(e instanceof Wallmaster){
                return false;
            }
            else{
                for(Rectangle r : m.getWalls()){
                    checkTile(e, r, 0, 0, i);
                }
                for(Tile[] ts : m.getTiles()){
                    for(Tile t : ts){
                        if(t.getCollision() == Collision.WALL){
                            boolean nowon = checkTile(e, t.getZone(), t.getX(), t.getY(), i);
                            if(nowon){
                                puffer.add(t);
                            }
                        }
                    }
                }
                ArrayList<Block> puffer2 = new ArrayList<>();
                for(Block b : m.getBlocks()){
                    boolean nowon = checkTile(e, b.getZone(), b.getX(), b.getY(), i);
                    if(nowon){
                        puffer2.add(b);
                    }
                }
                for(Block b : puffer2){
                    pufferEinloesen(e, b.getZone(), b.getX(), b.getY());
                    min1treffer = true;
                }
                for(Tile t : puffer){
                    pufferEinloesen(e, t.getZone(), t.getX(), t.getY());
                    min1treffer = true;
                }
                if(e.getX() + (int) e.getZone().getX() < gamepanel.getRealTileSize()*2){
                    e.setX(gamepanel.getRealTileSize()*2);
                    min1treffer = true;
                }
                if(e.getY() + (int) e.getZone().getY() < gamepanel.getRealTileSize()*2){
                    e.setY(gamepanel.getRealTileSize()*2);
                    min1treffer = true;
                }
                if(e.getX() + (int) e.getZone().getX() + (int) e.getZone().getWidth() > gamepanel.getRealTileSize()*14){
                    e.setX(gamepanel.getRealTileSize()*14 - (int) e.getZone().getWidth());
                    min1treffer = true;
                }
                if(e.getY() + (int) e.getZone().getY() + (int) e.getZone().getHeight() > gamepanel.getRealTileSize()*9){
                    e.setY(gamepanel.getRealTileSize()*9 - (int) e.getZone().getHeight());
                    min1treffer = true;
                }
            }
            

        }
        if(e.getX() != exa || e.getY() != eya){
            return true;
        }
        return false;
    }

    public boolean checkTile(Enemy en, Rectangle rec, int x, int y, int i){
        int realEXMin = en.getX() + (int) en.getZone().getX();
        int realEXMax = en.getX() + (int) en.getZone().getX() + (int) en.getZone().getWidth();
        int realEYMin = en.getY() + (int) en.getZone().getY();
        int realEYMax = en.getY() + (int) en.getZone().getY() + (int) en.getZone().getHeight();

        int realTXMin = x + (int) rec.getX();
        int realTXMax = x + (int) rec.getX() + (int) rec.getWidth();
        int realTYMin = y + (int) rec.getY();
        int realTYMax = y + (int) rec.getY() + (int) rec.getHeight();

        if((realEXMin+0.5*(realEXMax-realEXMin)) > realTXMin && (realEXMin+0.5*(realEXMax-realEXMin)) < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            //System.out.println("Detected unten bei " + i);
            en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
            return false;
        }
        if((realEXMin+0.5*(realEXMax-realEXMin)) > realTXMin && (realEXMin+0.5*(realEXMax-realEXMin)) < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //System.out.println("Detected oben bei " + i);
            en.setY(realTYMax - (int)en.getZone().getY());
            return false;
        }
        if(realEXMin > realTXMin && realEXMin < realTXMax && (realEYMin+0.5*(realEYMax-realEYMin)) > realTYMin && (realEYMin+0.5*(realEYMax-realEYMin)) < realTYMax) {
            //System.out.println("Detected links bei " + i);
            en.setX(realTXMax - (int)en.getZone().getX());
            return false;
        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && (realEYMin+0.5*(realEYMax-realEYMin)) > realTYMin && (realEYMin+0.5*(realEYMax-realEYMin)) < realTYMax) {
            //System.out.println("Detected rechts bei " + i);
            en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
            return false;
        }


        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //obenlinks = true;
            //System.out.println("Detected obenlinks bei " + i);
            return true;
        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            //untenrechts = true;
            //System.out.println("Detected untenrechts bei " + i);
            return true;

        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //obenrechts = true;
            //System.out.println("Detected obenrechts bei " + i);
            return true;

        }
        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            //untenlinks = true;
            //System.out.println("Detected untenlinks bei " + i);
            return true;

        }
        return false;
    }
    private void pufferEinloesen(Enemy en, Rectangle rec, int x, int y){
        int realEXMin = en.getX() + (int) en.getZone().getX();
        int realEXMax = en.getX() + (int) en.getZone().getX() + (int) en.getZone().getWidth();
        int realEYMin = en.getY() + (int) en.getZone().getY();
        int realEYMax = en.getY() + (int) en.getZone().getY() + (int) en.getZone().getHeight();
        int realTXMin = x + (int) rec.getX();
        int realTXMax = x + (int) rec.getX() + (int) rec.getWidth();
        int realTYMin = y + (int) rec.getY();
        int realTYMax = y + (int) rec.getY() + (int) rec.getHeight();

        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            //System.out.println("Puffer darf eingelöst werden");
            if((realTYMax - realEYMin) < (realTXMax - realEXMin)){
                en.setY(realTYMax - (int)en.getZone().getY());
            }
            else{
                en.setX(realTXMax - (int)en.getZone().getX());
            }
        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            if((realEYMax - realTYMin) < (realEXMax - realTXMin)){
                en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
            }
            else{
                en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
            }

        }
        if(realEXMax > realTXMin && realEXMax < realTXMax && realEYMin > realTYMin && realEYMin < realTYMax){
            if((realTYMax - realEYMin) < (realEXMax - realTXMin)){
                en.setY(realTYMax - (int)en.getZone().getY());
            }
            else{
                en.setX(realTXMin - (int)en.getZone().getX() - (int)en.getZone().getWidth());
            }

        }
        if(realEXMin > realTXMin && realEXMin < realTXMax && realEYMax > realTYMin && realEYMax < realTYMax){
            if((realEYMax - realTYMin) <= (realTXMax - realEXMin)){
                en.setY(realTYMin - (int)en.getZone().getY() - (int)en.getZone().getHeight());
            }
            else{
                en.setX(realTXMax - (int)en.getZone().getX());
            }

        }
    }

    public boolean checkAllPlayerEnemy(Player en){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        Rectangle echteZone = new Rectangle((int)(en.getX() + en.getZone().getX()), (int)(en.getY() + en.getZone().getY()), (int)(en.getZone().getWidth()), (int)(en.getZone().getHeight()));
        for (Enemy e : m.getEnemies()) {
            if(e instanceof Wallmaster w){
                boolean treffer = checkWallmaster(en.getZone(), en.getX(), en.getY(), w.getDamagezone(), w.getX(), w.getY());
                if(treffer && w.getState() != 9 && w.getState() != 10 && en.getInvisible() == 0){
                    Thread t = new Thread(() -> {
                        gamepanel.setPause(true);
                        int i = 0;
                        System.out.println("Hand:"  + w.getY());
                        while(w.getY() > 0-gamepanel.getRealTileSize()){
                            System.out.println(i);
                            i++;
                            w.setX(en.getX());
                            w.setY(w.getY()- 4);
                            en.setY(w.getY());
                            try {
                                Thread.sleep(10);
                            } catch (InterruptedException e1) {
                                e1.printStackTrace();
                            }
                        }
                        w.reset();
                        gamepanel.getTilemanager().setMapAktive(1);
                        en.setX((int)(7.5 * gamepanel.getRealTileSize()));
                        en.setY((int)(9 * gamepanel.getRealTileSize()));
                        gamepanel.setPause(false);

                    });
                    t.start();
                    return false;
                }
            }
            else{
                Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getDamagezone().getX()), (int)(e.getY() + e.getDamagezone().getY()), (int)(e.getDamagezone().getWidth()), (int)(e.getDamagezone().getHeight()));
                boolean treffer = check2Rectangle(echteZone, echteDamageZone);                if(treffer && e.getState() != 9 && e.getState() != 10 && en.getInvisible() == 0){
                    //System.out.println("treffer!!");
                    en.removeHeart(e.getDamage());
                    for(int i = 0; i < 8; i++){
                        switch(en.getDirection()){
                            case Direction.UP:
                                en.setY(en.getY() + (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.DOWN:
                                en.setY(en.getY() - (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.LEFT:
                                en.setX(en.getX() + (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.RIGHT:
                                en.setX(en.getX() - (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            default:
                                break;
                            
                        }
                        gamepanel.getCollisionchecker().checkAllTiles(gamepanel.getPlayer());
                        gamepanel.getCollisionchecker().checkAllBlocks(gamepanel.getPlayer());
                    }
                    return true;
                }
            }
        }
        for (Spike e : m.getSpikes()) {
            Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getZone().getX()), (int)(e.getY() + e.getZone().getY()), (int)(e.getZone().getWidth()), (int)(e.getZone().getHeight()));
            boolean treffer = check2Rectangle(echteZone, echteDamageZone);
            if(treffer && e.getState() != 9 && e.getState() != 10 && en.getInvisible() == 0){
                System.out.println("treffer!!");
                en.removeHeart(e.getDamage());
                for(int i = 0; i < 8; i++){
                        switch(en.getDirection()){
                            case Direction.UP:
                                en.setY(en.getY() + (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.DOWN:
                                en.setY(en.getY() - (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.LEFT:
                                en.setX(en.getX() + (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.RIGHT:
                                en.setX(en.getX() - (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            default:
                                break;
                            
                        }
                        gamepanel.getCollisionchecker().checkAllTiles(gamepanel.getPlayer());
                        gamepanel.getCollisionchecker().checkAllBlocks(gamepanel.getPlayer());
                    }
                return true;
            }
        }
        for (Flame e : m.getFlames()) {
            Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getZone().getX()), (int)(e.getY() + e.getZone().getY()), (int)(e.getZone().getWidth()), (int)(e.getZone().getHeight()));
            boolean treffer = check2Rectangle(echteZone, echteDamageZone);
            if(treffer && en.getInvisible() == 0){
                System.out.println("treffer!!");
                en.removeHeart(e.getDamage());
                for(int i = 0; i < 8; i++){
                        switch(en.getDirection()){
                            case Direction.UP:
                                en.setY(en.getY() + (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.DOWN:
                                en.setY(en.getY() - (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.LEFT:
                                en.setX(en.getX() + (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            case Direction.RIGHT:
                                en.setX(en.getX() - (int)(gamepanel.getRealTileSize()*0.2));
                                break;
                            default:
                                break;
                            
                        }
                        gamepanel.getCollisionchecker().checkAllTiles(gamepanel.getPlayer());
                        gamepanel.getCollisionchecker().checkAllBlocks(gamepanel.getPlayer());
                    }
                return true;
            }
        }
        return false;
    }
    public boolean checkAllEnemySword(Sword s, Player p){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        ArrayList<Enemy> death = new ArrayList<>();
        Rectangle echteZone = new Rectangle((int)(s.getX() + s.getZone().getX()), (int)(s.getY() + s.getZone().getY()), (int)(s.getZone().getWidth()), (int)(s.getZone().getHeight()));
        for (Enemy e : m.getEnemies()) {
            boolean treffer;
            Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getDamagezone().getX()), (int)(e.getY() + e.getDamagezone().getY()), (int)(e.getDamagezone().getWidth()), (int)(e.getDamagezone().getHeight()));
            treffer = check2Rectangle(echteZone, echteDamageZone);
            if(treffer && e.getState() != 9 && e.getState() != 10 && e.getInvisible() == 0){
                System.out.println("treffer!!" + e.getHealth());
                e.setHealth(e.getHealth()-s.getDamage());
                if(e instanceof Slime){
                    gamepanel.playSound("enemydamage2");
                }
                else if(e instanceof Bat){
                    gamepanel.playSound("enemydamage2");
                }
                else{
                    gamepanel.playSound("enemydamage1");
                }
                e.setInvisible(20);
                e.setStunned(0);
                if(e.getHealth() <= 0){
                    System.out.println("enemy deatgh!!");
                    death.add(e);
                }
                else{
                    if(!(e instanceof Dragon)){
                        for(int i = 0; i < 8; i++){
                            switch(p.getDirection()){
                                case Direction.DOWN:
                                    e.setY(e.getY() + (int)(gamepanel.getRealTileSize()*0.2));
                                    break;
                                case Direction.UP:
                                    e.setY(e.getY() - (int)(gamepanel.getRealTileSize()*0.2));
                                    break;
                                case Direction.LEFT:
                                    e.setX(e.getX() - (int)(gamepanel.getRealTileSize()*0.2));
                                    break;
                                case Direction.RIGHT:
                                    e.setX(e.getX() + (int)(gamepanel.getRealTileSize()*0.2));
                                    break;
                            }
                            gamepanel.getCollisionchecker().checkAllTilesForEnemy(e);
                        }
                    }
                }
            }
        }
        for(Enemy e : death){
            e.setStatedauer(0);
            e.setState(9);
        }
        ArrayList<Collectible> collect = new ArrayList<>();
        for(Collectible c : m.getItems()){
            boolean treffer = checkSwordItem(s, c);
            if(treffer){
                c.addValue(p);
                collect.add(c);
            }
        }
        for(Collectible c : collect){
            m.removeItem(c);
        }
        return false;
    }

    public boolean checkWallmaster(Rectangle rec, int x, int y, Rectangle rec2, int x2, int y2){
        int realEXMin = x2 + (int) rec2.getX();
        int realEXMax = x2 + (int) rec2.getX() + (int) rec2.getWidth();
        int realEYMin = y2 + (int) rec2.getY();
        int realEYMax = y2 + (int) rec2.getY() + (int) rec2.getHeight();
        int px = realEXMin + (realEXMax-realEXMin)/2;
        int py = realEYMin + (realEYMax-realEYMin)/2;

        int realTXMin = x + (int) rec.getX();
        int realTXMax = x + (int) rec.getX() + (int) rec.getWidth();
        int realTYMin = y + (int) rec.getY();
        int realTYMax = y + (int) rec.getY() + (int) rec.getHeight();
        return (px > realTXMin && px < realTXMax && py > realTYMin && py < realTYMax);
    }
    public Direction checkSpike(Player p, Spike s){
        int realEXMin = p.getX() + (int) p.getZone().getX();
        int realEXMax = p.getX() + (int) p.getZone().getX() + (int) p.getZone().getWidth();
        int realEYMin = p.getY() + (int) p.getZone().getY();
        int realEYMax = p.getY() + (int) p.getZone().getY() + (int) p.getZone().getHeight();

        int realSXMin = s.getX() + (int) s.getZone().getX();
        int realSXMax = s.getX() + (int) s.getZone().getX() + (int) s.getZone().getWidth();
        int realSYMin = s.getY() + (int) s.getZone().getY();
        int realSYMax = s.getY() + (int) s.getZone().getY() + (int) s.getZone().getHeight();
        int realSXCenter = realSXMin + (int)((realSXMax - realSXMin)*0.5);
        int realSYCenter = realSYMin + (int)((realSYMax - realSYMin)*0.5);

        if((realEXMin > realSXMin && realEXMin < realSXMax) || (realEXMax > realSXMin && realEXMax < realSXMax)){
            if(realEYMin > realSYCenter){
                return Direction.DOWN;
            }
            else{
                return Direction.UP;
            }

        }
        else if((realEYMin > realSYMin && realEYMin < realSYMax) || (realEYMax > realSYMin && realEYMax < realSYMax)){
            if(realEXMin > realSXCenter){
                return Direction.RIGHT;
            }
            else{
                return Direction.LEFT;
            }
        }
        return null;
    }

    public boolean checkExplosion(Bomb b){
        DungeonMap2 m = gamepanel.getTilemanager().getAktiveMap();
        ArrayList<Enemy> death = new ArrayList<>();
        System.out.println("Checke Explosion fuer enemies");
        Rectangle echteExplosion = new Rectangle((int)(b.getX() + b.getZone().getX()), (int)(b.getY() + b.getZone().getY()), (int)(b.getZone().getWidth()), (int)(b.getZone().getHeight()));
        for (Enemy e : m.getEnemies()) {
            Rectangle echteDamageZone = new Rectangle((int)(e.getX() + e.getDamagezone().getX()), (int)(e.getY() + e.getDamagezone().getY()), (int)(e.getDamagezone().getWidth()), (int)(e.getDamagezone().getHeight()));
            boolean treffer = check2Rectangle(echteExplosion, echteDamageZone);
            //System.out.println("Checke Enemy treffer:" + treffer);
            if(treffer && e.getState() != 9 && e.getState() != 10 && e.getInvisible() == 0){
                System.out.println("treffer!!" + e.getHealth());
                e.setHealth(e.getHealth()-b.getDamage());
                if(e instanceof Slime){
                    gamepanel.playSound("enemydamage2");
                }
                else if(e instanceof Bat){
                    gamepanel.playSound("enemydamage2");
                }
                else{
                    gamepanel.playSound("enemydamage1");
                }
                e.setInvisible(20);
                e.setStunned(0);
                if(!(e instanceof Dragon)){
                    radialThrowback(e, e.getDamagezone(), b.getX(), b.getY(),  b.getZone());
                }
                if(e.getHealth() <= 0){
                    System.out.println("enemy deatgh!!");
                    death.add(e);
                }
            }
        }
        for(Enemy e : death){
            e.setStatedauer(0);
            e.setState(9);
        }
        if(m.getDoors() != null){
            for(Door d : m.getDoors()){
                if(d instanceof BombDoor bd && d.isLocked()){
                    if(bd.openPerBomb(b, gamepanel)){
                        bd.open(gamepanel);
                    }
                }
            }
        }
        Rectangle echteDamageZone = new Rectangle((int)(gamepanel.getPlayer().getX() + gamepanel.getPlayer().getZone().getX()), (int)(gamepanel.getPlayer().getY() + gamepanel.getPlayer().getZone().getY()), (int)(gamepanel.getPlayer().getZone().getWidth()), (int)(gamepanel.getPlayer().getZone().getHeight()));
        boolean treffer = check2Rectangle(echteExplosion, echteDamageZone);
        if(treffer && gamepanel.getPlayer().getInvisible() == 0){
                gamepanel.getPlayer().removeHeart(2);
                gamepanel.getPlayer().setInvisible(30);
                radialThrowback(gamepanel.getPlayer(), gamepanel.getPlayer().getZone(), b.getX(), b.getY(),  b.getZone());
                Thread t = gamepanel.getPlayer().getT();
                if(t.isAlive()) t.interrupt();
                gamepanel.getPlayer().setAttacking(false);
                gamepanel.getPlayer().setBombing(false);
                gamepanel.getPlayer().setArrow(false);
                gamepanel.getPlayer().setBummerang(false);

            }

        return false;
    }

    public boolean check2Rectangle(Rectangle rec1, Rectangle rec2){
        return (
            rec1.x < rec2.x + rec2.width &&
            rec1.x + rec1.width > rec2.x &&
            rec1.y < rec2.y + rec2.height &&
            rec1.y + rec1.height > rec2.y
        );
    }

    public void radialThrowback(Entity e, Rectangle rec, int bx, int by, Rectangle brec){
        int EX = e.getX() + (int) rec.getX() + (int)(0.5*((e.getX() + (int) rec.getX() + (int) rec.getWidth() -(e.getX() + (int) rec.getX()))));
        int EY = e.getY() + (int) rec.getY() + (int)(0.5*((e.getY() + (int) rec.getY() + (int) rec.getHeight() -(e.getY() + (int) rec.getY()))));
        int BX = bx + (int) brec.getX() + (int)(0.5*((bx + (int) brec.getX() + (int) brec.getWidth() -(bx + (int) brec.getX()))));
        int BY = by + (int) brec.getY() + (int)(0.5*((by + (int) brec.getY() + (int) brec.getHeight() -(by + (int) brec.getY()))));
        double deltaX = (EX-BX);
        double deltaY = (EY-BY);
        double l = Math.sqrt(deltaX * deltaX + deltaY * deltaY);
        double ndeltaX = deltaX/l;
        double ndeltaY = deltaY/l;
        for(int i = 0; i < 8; i++){
            e.setX(e.getX() + (int)(ndeltaX*0.2*gamepanel.getRealTileSize()));
            e.setY(e.getY() + (int)(ndeltaY*0.2*gamepanel.getRealTileSize()));
            if(e instanceof Enemy en){
                gamepanel.getCollisionchecker().checkAllTilesForEnemy(en);
            }
            else{
                checkAllTiles(e);
                checkAllBlocks(e);
            }
        }
    }
}
