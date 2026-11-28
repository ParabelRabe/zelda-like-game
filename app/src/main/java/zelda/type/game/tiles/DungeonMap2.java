package zelda.type.game.tiles;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Bat;
import zelda.type.game.entity.Enemy;
import zelda.type.game.entity.Flame;
import zelda.type.game.entity.NPC;
import zelda.type.game.entity.Spike;
import zelda.type.game.entity.Wallmaster;
import zelda.type.game.enums.Collision;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.Arrow;
import zelda.type.game.items.Bomb;
import zelda.type.game.items.Bummerang;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.Fairy;
import zelda.type.game.items.FireBall;
import zelda.type.game.roomobjects.Block;
import zelda.type.game.roomobjects.Door;
import zelda.type.game.roomobjects.SwitchDoor;
import zelda.type.game.roomobjects.Text;

public class DungeonMap2 {
    Tile [][] tiles;
    GamePanel gamepanel;
    ArrayList<Entrance> entrances;
    ArrayList<Rectangle> walls;
    ArrayList<Block> blocks;
    Door[] doors;
    ArrayList<Collectible> items;
    ArrayList<Enemy> enemies;
    ArrayList<Spike> spikes;
    ArrayList<Bomb> bombs;
    ArrayList<Arrow> arrows;
    ArrayList<FireBall> fireballs;
    ArrayList<Bummerang> bummerangs;
    Collectible belohnung;
    ArrayList<Flame> flames;
    ArrayList<NPC> npcs;
    Text text;
    int playerpointerX;
    int playerpointerY;
    BufferedImage layout;
    MapReader mr;



    public DungeonMap2(GamePanel gamepanel, int px, int py, MapReader mr){
        this.gamepanel = gamepanel;
        tiles = new Tile[this.gamepanel.getMaxScreenSizePerTileY()-4][this.gamepanel.getMaxScreenSizePerTileX()-4];
        entrances = new ArrayList<>();
        blocks = new ArrayList<>();
        doors = new Door[4];
        items = new ArrayList<>();
        enemies = new ArrayList<>();
        spikes = new ArrayList<>();
        bombs = new ArrayList<>();
        arrows = new ArrayList<>();
        bummerangs = new ArrayList<>();
        flames = new ArrayList<>();
        npcs = new ArrayList<>();
        fireballs = new ArrayList<>();
        text = null;
        this.playerpointerX = px;
        this.playerpointerY = py;
        this.mr = mr;

        loadDefault();
    }
    public void loadDefault(){
        layout = mr.getImage("Layout");
        walls = new ArrayList<>();
        walls.add(new Rectangle(0, 0, (int)(gamepanel.getRealTileSize()*7), (int)(gamepanel.getRealTileSize()*1.7)));
        walls.add(new Rectangle(0, 0, gamepanel.getRealTileSize()*2, (int)(gamepanel.getRealTileSize()*4.5)));
        walls.add(new Rectangle(gamepanel.getRealTileSize()*9, 0, gamepanel.getRealTileSize()*7, (int)(gamepanel.getRealTileSize()*1.7)));
        walls.add(new Rectangle(gamepanel.getRealTileSize()*14, 0, gamepanel.getRealTileSize()*2, (int)(gamepanel.getRealTileSize()*4.5)));
        walls.add(new Rectangle(0, gamepanel.getRealTileSize()*9, gamepanel.getRealTileSize()*7, gamepanel.getRealTileSize()*2));
        walls.add(new Rectangle(0, (int)(gamepanel.getRealTileSize()*6.5), gamepanel.getRealTileSize()*2, (int)(gamepanel.getRealTileSize()*4.5)));
        walls.add(new Rectangle(gamepanel.getRealTileSize()*9, gamepanel.getRealTileSize()*9, gamepanel.getRealTileSize()*7, gamepanel.getRealTileSize()*2));
        walls.add(new Rectangle(gamepanel.getRealTileSize()*14, (int)(gamepanel.getRealTileSize()*6.5), gamepanel.getRealTileSize()*2, (int)(gamepanel.getRealTileSize()*4.5)));
        doors[0] = new Door(true, Direction.UP, -1, Direction.DOWN, gamepanel, mr);
        doors[1] = new Door(true, Direction.RIGHT, -1, Direction.LEFT, gamepanel, mr);
        doors[2] = new Door(true, Direction.DOWN, -1, Direction.UP, gamepanel, mr);
        doors[3] = new Door(true, Direction.LEFT, -1, Direction.RIGHT, gamepanel, mr);
    }

    public void checkDoors(){
        if(doors != null){
            for(Door d : doors){
                if(d instanceof SwitchDoor){
                    if(((SwitchDoor) d).getBlock() == null){
                        if(enemies.isEmpty()){
                            d.open(gamepanel);
                        }
                    }
                    else{
                        d.checkOpen(null, gamepanel);
                    }
                }
            }
        }
    }

    public void addBlock(int x, int y, Block block){
        block.setX(x*gamepanel.getRealTileSize());
        block.setY(y*gamepanel.getRealTileSize());
        blocks.add(block);
    }
    public void addTile(int x, int y, Tile tile){
        tile.setX((x+2)*gamepanel.getRealTileSize());
        tile.setY((y+2)*gamepanel.getRealTileSize());
        tiles[y][x] = tile;
    }
    public void addEntrance(Entrance e){
        entrances.add(e);
    }
    public ArrayList<Entrance> getEntrances(){
        return entrances;
    }

    public Tile getTile(int x, int y){
        return tiles[y][x];
    }

    public Tile[][] getTiles(){
        return tiles;
    }

    public void update(){
        for(Collectible c : items){
            if(c instanceof Fairy f){
                f.update();
            }
        }
        ArrayList<Enemy> death = new ArrayList<>();
        for(Enemy e : enemies){
            e.update();
            if(e.getState() == 10){
                death.add(e);
            }
        }
        for(Enemy e : death){
            removeEnemy(e);
        }
        if(enemies.isEmpty()){
            if(belohnung != null){
                items.add(belohnung);
                belohnung = null;
                gamepanel.playSound("mysterySolved");
            }
        }
        for(Spike s : spikes){
            s.update();
        }
        ArrayList<Bomb> expl = new ArrayList<>();
        for(Bomb s : bombs){
            s.update();
            if(s.isExploded()){
                expl.add(s);
            }
        }
        for(Bomb s : expl){
            bombs.remove(s);
        }
        ArrayList<Arrow> expl2 = new ArrayList<>();
        for(Arrow s : arrows){
            s.update();
            if(s.isExploded()){
                expl2.add(s);
            }
        }
        for(Arrow s : expl2){
            arrows.remove(s);
        }
        ArrayList<Bummerang> expl3 = new ArrayList<>();
        for(Bummerang s : bummerangs){
            s.update();
            if(s.isExploded()){
                expl3.add(s);
            }
        }
        for(Bummerang s : expl3){
            s.getTarget().setHasBummerang(true);
            bummerangs.remove(s);
        }
        for(Flame s : flames){
            s.update();
        }
        if(text != null){
            text.update();
        }
        ArrayList<FireBall> expl4 = new ArrayList<>();
        for(FireBall s : fireballs){
            s.update();
            if(s.isExploded()){
                expl4.add(s);
            }
        }
        for(FireBall s : expl4){
            fireballs.remove(s);
        }


    }

    public void draw(Graphics2D g2){
        g2.drawImage(layout, 0, 0, gamepanel.getMaxScreenSizeX(), gamepanel.getMaxScreenSizeY(), null);
        for (Tile[] tile1 : tiles) {
            for (Tile tile : tile1) {
                g2.drawImage(tile.image, tile.getX(), tile.getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                if (tile.getCollision() != Collision.NONE && gamepanel.isZoneanzeigen()) {
                    g2.fillRect(tile.getX() + (int) tile.getZone().getX(), tile.getY() + (int) tile.getZone().getY(), (int) tile.getZone().getWidth(), (int) tile.getZone().getHeight());
                }
            }
        }
        if(gamepanel.isZoneanzeigen()){
            for(Rectangle r : walls){
                g2.fillRect((int)r.getX(), (int)r.getY(), (int) r.getWidth(), (int) r.getHeight());
            }
        }
        for(Block b : blocks){
            g2.drawImage(b.getImage(), b.getX(), b.getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
            if(gamepanel.isZoneanzeigen()) g2.fillRect(b.getX() + (int)b.getZone().getX(), b.getY() + (int)b.getZone().getY(), (int)b.getZone().getWidth(), (int)b.getZone().getHeight());
        }
        if(doors != null){
            for(Door d : doors){
                if(d.isLocked()){
                    g2.drawImage(d.getImage(), d.getX(), d.getY(), gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2, null);
                    if(gamepanel.isZoneanzeigen()){
                        g2.setColor(new Color(0, 100, 0));
                        g2.fillRect(d.getX(), d.getY(), (int)d.getZone().getWidth(), (int)d.getZone().getHeight());
                        g2.setColor(new Color(50, 50, 50));
                    }
                }
                else{
                    g2.drawImage(d.getOpenimage(), d.getX(), d.getY(), gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2, null);
                    if(gamepanel.isZoneanzeigen()){
                        g2.setColor(new Color(0, 100, 0));
                        g2.fillRect(d.getX() + (int)d.getOpenzone1().getX(), d.getY() + (int)d.getOpenzone1().getY(), (int)d.getOpenzone1().getWidth(), (int)d.getOpenzone1().getHeight());
                        g2.fillRect(d.getX() + (int)d.getOpenzone2().getX(), d.getY() + (int)d.getOpenzone2().getY(), (int)d.getOpenzone2().getWidth(), (int)d.getOpenzone2().getHeight());
                        g2.setColor(new Color(50, 50, 50));
                    }
                }
            }
        }
        //System.out.println("starte items");
        for(Collectible i : items){
            //System.out.println("Male items");
            g2.drawImage(i.getImage(), i.getX(), i.getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                if(gamepanel.isZoneanzeigen()){
                    g2.setColor(new Color(0, 0, 100));
                    g2.fillRect(i.getX()+(int)i.getZone().getX(), i.getY()+(int)i.getZone().getY(), (int)i.getZone().getWidth(), (int)i.getZone().getHeight());
                    g2.setColor(new Color(50, 50, 50));
                }
        }
        //System.out.println("ende items");
        for(Enemy e : enemies){
            if(!(e instanceof Bat || e instanceof Wallmaster)){
                e.draw(g2);
            }
        }
        for(Spike s : spikes){
            s.draw(g2);
        }
        for(Bomb s : bombs){
            s.draw(g2);
        }
        for(Arrow s : arrows){
            s.draw(g2);
        }
        for(FireBall s : fireballs){
            s.draw(g2);
        }
        for(Bummerang s : bummerangs){
            s.draw(g2);
        }
        for(Flame s : flames){
            s.draw(g2);
        }
        for(NPC s : npcs){
            s.draw(g2);
        }
    }

    public void draw2(Graphics2D g2){
        for(Enemy e : enemies){
            if((e instanceof Wallmaster)){
                e.draw(g2);
            }
        }
        if(doors != null){
            for(Door d : doors){
                if(!d.isLocked()){
                    g2.drawImage(d.getOpenimageOverlay(), d.getX(), d.getY(), gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2, null);
                }
            }
        }
        /*
        for(int i = 0; i < gamepanel.getMaxScreenSizePerTileY(); i++){
            if(i == 0 || i == gamepanel.getMaxScreenSizePerTileY()-1){
                for(int j = 0; j < gamepanel.getMaxScreenSizePerTileX(); j++){
                    g2.drawImage(tiles[i][j].image, tiles[i][j].getX(), tiles[i][j].getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                    if(tiles[i][j].getCollision() != Collision.NONE && gamepanel.isZoneanzeigen()){
                        g2.fillRect(tiles[i][j].getX() + (int)tiles[i][j].getZone().getX(), tiles[i][j].getY() + (int)tiles[i][j].getZone().getY(), (int)tiles[i][j].getZone().getWidth(), (int)tiles[i][j].getZone().getHeight());
                    }
                }
            }
            else{
                g2.drawImage(tiles[i][0].image, tiles[i][0].getX(), tiles[i][0].getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                g2.drawImage(tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].image, tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getX(), tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                if(tiles[i][0].getCollision() != Collision.NONE && gamepanel.isZoneanzeigen()){
                    g2.fillRect(tiles[i][0].getX() + (int)tiles[i][0].getZone().getX(), tiles[i][0].getY() + (int)tiles[i][0].getZone().getY(), (int)tiles[i][0].getZone().getWidth(), (int)tiles[i][0].getZone().getHeight());
                }
                if(tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getCollision() != Collision.NONE && gamepanel.isZoneanzeigen()){
                    g2.fillRect(tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getX() + (int)tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getZone().getX(), tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getY() + (int)tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getZone().getY(), (int)tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getZone().getWidth(), (int)tiles[i][gamepanel.getMaxScreenSizePerTileX()-1].getZone().getHeight());
                }
            }
        }
        */
        if(text != null){
            text.draw(g2);
        }
        g2.setColor(new Color(100, 0, 0));
        for(Enemy e : enemies){
            if(e instanceof Bat){
                e.draw(g2);
            }
        }
        if(gamepanel.isZoneanzeigen()){
            for(Entrance e : entrances){
                //System.out.println("Entrance bei " + e.getX() + " " + e.getY());
                g2.fillRect((int)e.getX()+(int)e.getZone().getX(), (int)e.getY()+(int)e.getZone().getY(), (int)e.getZone().getWidth(), (int)e.getZone().getHeight());
            }
        }
    }
    public void setTiles(Tile[][] tiles) {
        this.tiles = tiles;
    }
    public GamePanel getGamepanel() {
        return gamepanel;
    }
    public void setGamepanel(GamePanel gamepanel) {
        this.gamepanel = gamepanel;
    }
    public void setEntrances(ArrayList<Entrance> entrances) {
        this.entrances = entrances;
    }
    public ArrayList<Block> getBlocks() {
        return blocks;
    }
    public void setBlocks(ArrayList<Block> blocks) {
        this.blocks = blocks;
    }
    public void addDoor(Door d) {
        switch(d.getAusrichtung()){
            case Direction.UP: doors[0] = d;
            break;
            case Direction.LEFT: doors[3] = d;
            break;
            case Direction.RIGHT: doors[1] = d;
            break;
            case Direction.DOWN: doors[2] = d;
            break;
        }
    }
    public Door[] getDoors() {
        return doors;
    }
    public void setDoors(Door[] doors) {
        this.doors = doors;
    }
    public ArrayList<Collectible> getItems() {
        return items;
    }
    public void setItems(ArrayList<Collectible> items) {
        this.items = items;
    }
    public void addItem(Collectible t){
        items.add(t);
    }
    public void removeItem(Collectible t){
        items.remove(t);
    }
    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
    public void setEnemies(ArrayList<Enemy> enemies) {
        this.enemies = enemies;
    }
    public void addEnemy(Enemy t){
        enemies.add(t);
    }
    public void removeEnemy(Enemy t){
        Collectible c = t.getDrop();
        if(c != null){
            c.setX(t.getX());
            c.setY(t.getY());
            items.add(c);
            gamepanel.playSound("enemy Drop");
        }
        else{
            gamepanel.playSound("enemydeath");
        }
        enemies.remove(t);
    }
    public Collectible getBelohnung() {
        return belohnung;
    }
    public void setBelohnung(Collectible belohnung) {
        this.belohnung = belohnung;
    }
    public ArrayList<Spike> getSpikes() {
        return spikes;
    }
    public void setSpikes(ArrayList<Spike> spikes) {
        this.spikes = spikes;
    }
    public void addSpike(Spike s){
        spikes.add(s);
    }
    public ArrayList<Bomb> getBombs() {
        return bombs;
    }
    public void setBombs(ArrayList<Bomb> bombs) {
        this.bombs = bombs;
    }

    public void addBomb(Bomb t){
        bombs.add(t);
    }
    public void removeBomb(Bomb t){
        bombs.remove(t);
    }
    public ArrayList<Arrow> getArrows() {
        return arrows;
    }
    public void setArrows(ArrayList<Arrow> arrows) {
        this.arrows = arrows;
    }
    public void addArrow(Arrow t){
        arrows.add(t);
    }
    public ArrayList<Bummerang> getBummerangs() {
        return bummerangs;
    }
    public void setBummerangs(ArrayList<Bummerang> bummerangs) {
        this.bummerangs = bummerangs;
    }
    public void addBummerang(Bummerang b){
        bummerangs.add(b);
    }
    public ArrayList<Flame> getFlames() {
        return flames;
    }
    public void setFlames(ArrayList<Flame> flames) {
        this.flames = flames;
    }
    public void addFlames(Flame t){
        flames.add(t);
    }
    public ArrayList<NPC> getNpcs() {
        return npcs;
    }
    public void setNpcs(ArrayList<NPC> npcs) {
        this.npcs = npcs;
    }
    public void addNpcs(NPC t){
        npcs.add(t);
    }
    public Text getText() {
        return text;
    }
    public void setText(Text text) {
        this.text = text;
    }
    public ArrayList<FireBall> getFireballs() {
        return fireballs;
    }
    public void setFireballs(ArrayList<FireBall> fireballs) {
        this.fireballs = fireballs;
    }
    public void addFireball(FireBall f){
        fireballs.add(f);
    }
    public int getPlayerpointerX() {
        return playerpointerX;
    }
    public void setPlayerpointerX(int playerpointerX) {
        this.playerpointerX = playerpointerX;
    }
    public int getPlayerpointerY() {
        return playerpointerY;
    }
    public void setPlayerpointerY(int playerpointerY) {
        this.playerpointerY = playerpointerY;
    }
    public ArrayList<Rectangle> getWalls() {
        return walls;
    }
    public void setWalls(ArrayList<Rectangle> walls) {
        this.walls = walls;
    }
    public void addWall(Rectangle wall) {
        this.walls.add(wall);
    }
    public BufferedImage getLayout() {
        return layout;
    }
    public void setLayout(BufferedImage layout) {
        this.layout = layout;
    }

    

}
