package zelda.type.game.tiles;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

import javax.imageio.ImageIO;

import zelda.type.game.GamePanel;
import zelda.type.game.entity.Bat;
import zelda.type.game.entity.Bokblin;
import zelda.type.game.entity.Dragon;
import zelda.type.game.entity.Flame;
import zelda.type.game.entity.NPC;
import zelda.type.game.entity.Slime;
import zelda.type.game.entity.Spike;
import zelda.type.game.entity.Stalfos;
import zelda.type.game.entity.Wallmaster;
import zelda.type.game.enums.Collision;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.BogenCollectible;
import zelda.type.game.items.BombCollectible;
import zelda.type.game.items.BummerangCollectible;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.CompassCollectible;
import zelda.type.game.items.Fairy;
import zelda.type.game.items.HeartCollectible;
import zelda.type.game.items.HeartContainer;
import zelda.type.game.items.KeyCollectible;
import zelda.type.game.items.MapCollectible;
import zelda.type.game.items.RubinCollectible;
import zelda.type.game.items.Triforce;
import zelda.type.game.roomobjects.Block;
import zelda.type.game.roomobjects.BombDoor;
import zelda.type.game.roomobjects.KeyDoor;
import zelda.type.game.roomobjects.NormDoor;
import zelda.type.game.roomobjects.SwitchDoor;
import zelda.type.game.roomobjects.Text;

public class MapReader {

    HashMap<String, Tile> alltiles;
    HashMap<String, BufferedImage> allObjectImages;
    GamePanel gamepanel;
    public MapReader(GamePanel gamepanel){
        alltiles = new HashMap<>();
        allObjectImages = new HashMap<>();
        this.gamepanel = gamepanel;
        loadObjectImages();
        loadTileImages();
    }

    public void loadTileImages(){
        try {
            alltiles.put("Schwarz", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Schwarz.png"))));
            alltiles.put("SchwarzX", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Schwarz.png")), new Rectangle((int)0, (int)0, (int)gamepanel.getRealTileSize(), (int)gamepanel.getRealTileSize()), Collision.WALL));
            alltiles.put("Boden", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Boden.png"))));
            alltiles.put("Drache1", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Drache1.png")), new Rectangle((int)0 + (int)gamepanel.getRealTileSize()*1/8, (int)0, (int)gamepanel.getRealTileSize()*3/4, (int)gamepanel.getRealTileSize()*2/3), Collision.WALL));
            alltiles.put("Drache2", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Drache2.png")), new Rectangle((int)0 + (int)gamepanel.getRealTileSize()*1/8, (int)0, (int)gamepanel.getRealTileSize()*3/4, (int)gamepanel.getRealTileSize()*2/3), Collision.WALL));
            alltiles.put("Drache3", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Drache3.png")), new Rectangle((int)0 + (int)gamepanel.getRealTileSize()*1/8, (int)0, (int)gamepanel.getRealTileSize()*3/4, (int)gamepanel.getRealTileSize()*2/3), Collision.WALL));
            alltiles.put("Drache4", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Drache4.png")), new Rectangle((int)0 + (int)gamepanel.getRealTileSize()*1/8, (int)0, (int)gamepanel.getRealTileSize()*3/4, (int)gamepanel.getRealTileSize()*2/3), Collision.WALL));
            alltiles.put("Sand", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Sand.png"))));
            alltiles.put("Wasser", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Wasser.png")), new Rectangle((int)0, (int)0, (int)gamepanel.getRealTileSize(), (int)gamepanel.getRealTileSize()), Collision.WALL));
            alltiles.put("Treppe", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Treppe.png"))));
            alltiles.put("KellerWand", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Keller/KellerWand.png")), new Rectangle((int)0, (int)0, (int)gamepanel.getRealTileSize(), (int)gamepanel.getRealTileSize()), Collision.WALL));
            alltiles.put("KellerTreppe", new Tile(ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Keller/KellerTreppe.png"))));

        } catch (Exception e) {
            e.printStackTrace(); 
        }
    }
    public void loadObjectImages(){
        try {
            allObjectImages.put("Block", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Objects/Block.png")));
            allObjectImages.put("KeyDoor1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/KeyDoor1.png")));
            allObjectImages.put("KeyDoor2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/KeyDoor2.png")));
            allObjectImages.put("KeyDoor3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/KeyDoor3.png")));
            allObjectImages.put("KeyDoor4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/KeyDoor4.png")));
            allObjectImages.put("SwitchDoor1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/SwitchDoor1.png")));
            allObjectImages.put("SwitchDoor2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/SwitchDoor2.png")));
            allObjectImages.put("SwitchDoor3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/SwitchDoor3.png")));
            allObjectImages.put("SwitchDoor4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/SwitchDoor4.png")));
            allObjectImages.put("BombDoor1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/BombDoor1.png")));
            allObjectImages.put("BombDoor2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/BombDoor2.png")));
            allObjectImages.put("BombDoor3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/BombDoor3.png")));
            allObjectImages.put("BombDoor4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/BombDoor4.png")));
            allObjectImages.put("HoleDoor1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor1.png")));
            allObjectImages.put("HoleDoor2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor2.png")));
            allObjectImages.put("HoleDoor3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor3.png")));
            allObjectImages.put("HoleDoor4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor4.png")));
            allObjectImages.put("OpenDoor1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor1.png")));
            allObjectImages.put("OpenDoor2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor2.png")));
            allObjectImages.put("OpenDoor3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor3.png")));
            allObjectImages.put("OpenDoor4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor4.png")));
            allObjectImages.put("HoleDoor1o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor1o.png")));
            allObjectImages.put("HoleDoor2o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor2o.png")));
            allObjectImages.put("HoleDoor3o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor3o.png")));
            allObjectImages.put("HoleDoor4o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/HoleDoor4o.png")));
            allObjectImages.put("OpenDoor1o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor1o.png")));
            allObjectImages.put("OpenDoor2o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor2o.png")));
            allObjectImages.put("OpenDoor3o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor3o.png")));
            allObjectImages.put("OpenDoor4o", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/OpenDoor4o.png")));
            allObjectImages.put("NoDoor1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/NoDoor1.png")));
            allObjectImages.put("NoDoor2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/NoDoor2.png")));
            allObjectImages.put("NoDoor3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/NoDoor3.png")));
            allObjectImages.put("NoDoor4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/AnnormalDoors/NoDoor4.png")));
            allObjectImages.put("Bomb", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/bomb.png")));
            allObjectImages.put("explosion1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/explosion1.png")));
            allObjectImages.put("explosion2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/explosion2.png")));
            allObjectImages.put("explosion3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/explosion3.png")));
            allObjectImages.put("Arrow", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/Arrow.png")));
            allObjectImages.put("arrowEnd", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/arrowEnd.png")));
            allObjectImages.put("Key", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/key.png")));
            allObjectImages.put("Rubin1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/rubin1.png")));
            allObjectImages.put("Rubin5", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/rubin5.png")));
            allObjectImages.put("HeartFull", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/heartFull.png")));
            allObjectImages.put("HeartHalf", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/heartHalf.png")));
            allObjectImages.put("HeartEmpty", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/heartEmpty.png")));
            allObjectImages.put("HeartContainer", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/HeartContainer.png")));
            allObjectImages.put("Fairy1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/fairy.png")));
            allObjectImages.put("Fairy2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/fairy2.png")));
            allObjectImages.put("nanako", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/npcs/nanako.png")));
            allObjectImages.put("dungeonmap", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/map.png")));
            allObjectImages.put("playerpoint", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/playerpoint.png")));
            allObjectImages.put("triforcepoint", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/triforcepoint.png")));
            allObjectImages.put("Compass", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/Compass.png")));
            allObjectImages.put("Map", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/Map.png")));
            allObjectImages.put("Right", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/Right.png")));
            allObjectImages.put("Left", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/Left.png")));
            allObjectImages.put("Up", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/Up.png")));
            allObjectImages.put("Down", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/Down.png")));
            allObjectImages.put("SwordUI", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/SwordUI.png")));
            allObjectImages.put("ArrowUI", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/ArrowUI.png")));
            allObjectImages.put("BombUI", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/BombUI.png")));
            allObjectImages.put("BummerangUI", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/UI/BummerangUI.png")));
            allObjectImages.put("Bummerang", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/Bummerang.png")));
            allObjectImages.put("Bogen", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/Bogen.png")));
            allObjectImages.put("Sword", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/sword.png")));
            allObjectImages.put("Triforce", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/items/Triforce.png")));
            allObjectImages.put("Layout", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Dungeon2.png")));
            allObjectImages.put("LayoutKeller", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Keller.png")));
            allObjectImages.put("death1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/death1.png")));
            allObjectImages.put("death2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/death2.png")));
            allObjectImages.put("death3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/death3.png")));
            allObjectImages.put("death4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/death4.png")));
            allObjectImages.put("FireBall1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/FireBall1.png")));
            allObjectImages.put("FireBall2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/FireBall2.png")));
            allObjectImages.put("FireBall3", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/FireBall3.png")));
            allObjectImages.put("FireBall4", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/FireBall4.png")));
            allObjectImages.put("flame1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/flame1.png")));
            allObjectImages.put("flame2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/flame2.png")));
            allObjectImages.put("Slime1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Slime1.png")));
            allObjectImages.put("Slime2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Slime2.png")));
            allObjectImages.put("Dragon1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Dragon1.png")));
            allObjectImages.put("Dragon2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Dragon2.png")));
            allObjectImages.put("DragonFire1", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/DragonFire1.png")));
            allObjectImages.put("DragonFire2", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/DragonFire2.png")));
            allObjectImages.put("Dragon1d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Dragon1d.png")));
            allObjectImages.put("Dragon2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/Dragon2d.png")));
            allObjectImages.put("DragonFire1d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/DragonFire1d.png")));
            allObjectImages.put("DragonFire2d", ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Enemies/DragonFire2d.png")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public DungeonMap2 readMap(String path, int px, int py){
        try {
            DungeonMap2 m = new DungeonMap2(gamepanel, px, py, this);
            InputStream is = getClass().getResourceAsStream(path);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            for(int y = 0; y < gamepanel.getMaxScreenSizePerTileY()-4; y++){
                String line = br.readLine();
                String[] words = line.split(":");
                for(int x = 0; x < gamepanel.getMaxScreenSizePerTileX()-4; x++){
                    //System.out.println("bis hier hin komme ich: " + y + " x: " + x);
                    if(alltiles.get(words[x])!= null){
                        //System.out.println("ist etwas drin");
                        m.addTile(x, y, alltiles.get(words[x]).copyMe());
                    }
                    else{
                        System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
                    }
                    //System.out.println("bin vorbei: " + x);
                }
            }
            boolean loop = true;
            while(loop){
                String line = br.readLine();
                if(line == null){
                    loop = false;
                }
                else{
                    String[] words = line.split(":");
                    if(words[0].equals("entrance")){
                        Entrance e = new Entrance(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()), Integer.parseInt(words[3]));
                        m.addEntrance(e);
                    }
                    else if(words[0].equals("wall")){
                        Rectangle e = new Rectangle(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize());
                        m.addWall(e);
                    }
                    else if(words[0].equals("block")){
                        boolean movable = false;
                        if(words[3].equals("true")){
                            movable = true;
                        }
                        Direction d;
                        d = switch (words[4]) {
                            case "UP" -> Direction.UP;
                            case "DOWN" -> Direction.DOWN;
                            case "LEFT" -> Direction.LEFT;
                            case "RIGHT" -> Direction.RIGHT;
                            default -> Direction.UP;
                        };
                        Block b = new Block(allObjectImages.get("Block"), new Rectangle(0, 0, gamepanel.getRealTileSize(), gamepanel.getRealTileSize()+2/3), movable, d);
                        m.addBlock(Integer.parseInt(words[1]), Integer.parseInt(words[2]), b);
                    }
                    else if(words[0].equals("switchdoor")){
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                            case "DOWN" :
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                break;
                            case "LEFT" :
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                break;
                            case "RIGHT" :
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                break;
                            default :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                        }
                        int index = Integer.parseInt(words[2]);
                        SwitchDoor d = null;
                        if(index == -1){
                            d = new SwitchDoor(true, ausrichtung, Integer.parseInt(words[3]), partnerdoorausrichtung, gamepanel, this);
                        }
                        else{
                            d = new SwitchDoor(true, m.getBlocks().get(index), ausrichtung, Integer.parseInt(words[3]), partnerdoorausrichtung, gamepanel, this);
                        }
                        m.addDoor(d);
                    }
                    else if(words[0].equals("keydoor")){
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                            case "DOWN" :
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                break;
                            case "LEFT" :
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                break;
                            case "RIGHT" :
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                break;
                            default :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                        }
                        KeyDoor d = new KeyDoor(true, ausrichtung, Integer.parseInt(words[2]), partnerdoorausrichtung, gamepanel, this);
                        m.addDoor(d);
                    }
                    else if(words[0].equals("normdoor")){
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                            case "DOWN" :
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                break;
                            case "LEFT" :
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                break;
                            case "RIGHT" :
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                break;
                            default :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                        }
                        NormDoor d = new NormDoor(true, ausrichtung, Integer.parseInt(words[2]), partnerdoorausrichtung, gamepanel, this);
                        m.addDoor(d);
                    }
                    else if(words[0].equals("bombdoor")){
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                            case "DOWN" :
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                break;
                            case "LEFT" :
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                break;
                            case "RIGHT" :
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                break;
                            default :
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                break;
                        }
                        BombDoor d = new BombDoor(true, ausrichtung, Integer.parseInt(words[2]), partnerdoorausrichtung, gamepanel, this);
                        m.addDoor(d);
                    }
                    else if(words[0].equals("bomb")){
                        BombCollectible i = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                        m.addItem(i);
                    }
                    else if(words[0].equals("compass")){
                        CompassCollectible i = new CompassCollectible(allObjectImages.get("Compass"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                        if(words[3].equals("1")){
                            m.setBelohnung(i);
                        }
                        else{
                            m.addItem(i);
                        }
                    }
                    else if(words[0].equals("map")){
                        MapCollectible i = new MapCollectible(allObjectImages.get("Map"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                        if(words[3].equals("1")){
                            m.setBelohnung(i);
                        }
                        else{
                            m.addItem(i);
                        }
                    }
                    else if(words[0].equals("fairy")){
                        Fairy i = new Fairy(allObjectImages.get("Fairy1"), allObjectImages.get("Fairy2"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 8, gamepanel);
                        m.addItem(i);
                    }
                    else if(words[0].equals("key")){
                        KeyCollectible i = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                        if(words[3].equals("1")){
                            m.setBelohnung(i);
                        }
                        else{
                            m.addItem(i);
                        }
                    }
                    else if(words[0].equals("bummerang")){
                        BummerangCollectible i = new BummerangCollectible(allObjectImages.get("Bummerang"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                        if(words[3].equals("1")){
                            m.setBelohnung(i);
                        }
                        else{
                            m.addItem(i);
                        }
                    }
                    else if(words[0].equals("bogen")){
                        BogenCollectible i = new BogenCollectible(allObjectImages.get("Bogen"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                        if(words[3].equals("1")){
                            m.setBelohnung(i);
                        }
                        else{
                            m.addItem(i);
                        }
                    }
                    else if(words[0].equals("heart")){
                        HeartCollectible i = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                        m.addItem(i);
                    }
                    else if(words[0].equals("triforce")){
                        Triforce i = new Triforce(allObjectImages.get("Triforce"), (int)((Integer.parseInt(words[1])+0.5)*gamepanel.getRealTileSize()), (int)((Integer.parseInt(words[2])+0.5)*gamepanel.getRealTileSize()), gamepanel);
                        m.addItem(i);
                    }
                    else if(words[0].equals("heartcontainer")){
                        HeartContainer i = new HeartContainer(allObjectImages.get("HeartContainer"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                        if(words[3].equals("1")){
                            m.setBelohnung(i);
                        }
                        else{
                            m.addItem(i);
                        }
                    }
                    else if(words[0].equals("flame")){
                        Flame i = new Flame(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        m.addFlames(i);
                    }
                    else if(words[0].equals("npc")){
                        NPC i = new NPC(Integer.parseInt(words[1]), Integer.parseInt(words[2]), allObjectImages.get(words[3]), gamepanel);
                        m.addNpcs(i);
                    }
                    else if(words[0].equals("rubin")){
                        int i = Integer.parseInt(words[3]);
                        RubinCollectible r;
                        if (i == 1) {
                            r = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), i, gamepanel);

                        }
                        else{
                            r = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), i, gamepanel);

                        }
                        m.addItem(r);
                    }
                    else if(words[0].equals("slime")){
                        Slime i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else{
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("wallmaster")){
                        Wallmaster i;
                        Collectible c;
                        Direction firstdirection;
                        switch (words[1]) {
                            case "UP" :
                                firstdirection = Direction.UP;
                                break;
                            case "DOWN" :
                                firstdirection = Direction.DOWN;
                                break;
                            case "LEFT" :
                                firstdirection = Direction.LEFT;
                                break;
                            case "RIGHT" :
                                firstdirection = Direction.RIGHT;
                                break;
                            default :
                                firstdirection = Direction.UP;
                                break;
                        }
                        if(!words[4].equals("null")){
                            if(words[4].equals("Bomb")){
                                c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), 1, gamepanel);                            }
                            else if(words[4].equals("heart")){
                                c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), 2, gamepanel);                            }
                            else if(words[4].equals("key")){
                                c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), 1, gamepanel);
                            }
                            else if(words[4].equals("rubin1")){
                                c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), 1, gamepanel);
                            }
                            else{
                                c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), 5, gamepanel);
                            }
                            i = new Wallmaster(Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), c, gamepanel, firstdirection, this);
                        }
                        else{
                            i = new Wallmaster(Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), gamepanel, firstdirection, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("bat")){
                        Bat i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else{
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("stalfos")){
                        Stalfos i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else{
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("bokblin")){
                        Bokblin i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel, this);

                        }
                        else{
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("dragon")){
                        Dragon i;
                        Collectible c;
                        if(words[1].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), 0, 0, 1, gamepanel);
                            i = new Dragon(c, gamepanel, this);
                        }
                        else if(words[1].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), 0, 0, 2, gamepanel);
                            i = new Dragon(c, gamepanel, this);
                        }
                        else if(words[1].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), 0, 0, 1, gamepanel);
                            i = new Dragon(c, gamepanel, this);
                        }
                        else if(words[1].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"),0, 0, 1, gamepanel);
                            i = new Dragon(c, gamepanel, this);
                        }
                        else if(words[1].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), 0, 0, 5, gamepanel);
                            i = new Dragon(c, gamepanel, this);
                        }
                        else{
                            i = new Dragon(gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("spike")){
                        Spike i = new Spike(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel);
                        m.addSpike(i);
                    }
                    else if(words[0].equals("text")){
                        Text t = new Text(words[1], gamepanel);
                        m.setText(t);
                    }
                    else if(words[0].equals("KELLERLAYOUT")){
                        m.setLayout(getImage("LayoutKeller"));
                        ArrayList<Rectangle> walls;
                        walls = new ArrayList<>();
                        walls.add(new Rectangle(0, 0, 3*gamepanel.getRealTileSize(), (int)(gamepanel.getRealTileSize()*2)));
                        walls.add(new Rectangle(4*gamepanel.getRealTileSize(), 0, 12*gamepanel.getRealTileSize(), (int)(gamepanel.getRealTileSize()*2)));
                        walls.add(new Rectangle(0, 0, gamepanel.getRealTileSize()*2, (int)(gamepanel.getMaxScreenSizeY())));
                        walls.add(new Rectangle(0, gamepanel.getRealTileSize()*9, gamepanel.getMaxScreenSizeX(), (int)(gamepanel.getRealTileSize()*2)));
                        walls.add(new Rectangle(gamepanel.getRealTileSize()*14, 0, gamepanel.getRealTileSize()*2, (int)(gamepanel.getMaxScreenSizeY())));
                        m.setWalls(walls);
                        m.setDoors(null);
                    }
                    else{
                        System.out.println("NotFound " + words[0]);
                    }
                }
            }
            return m;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public BufferedImage getImage(String path){
        if(alltiles.containsKey(path)){
            return allObjectImages.get(path);
        }
        else{
            //System.out.println("not found");
            return allObjectImages.get(path);
        }
    }

    public Tile getTile(String path){
        if(alltiles.containsKey(path)){
            return alltiles.get(path);
        }
        else{
            System.out.println("not found tile");
            return alltiles.get(path);
        }
    }

}
