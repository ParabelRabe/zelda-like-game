package zelda.type.game.tiles;

import java.awt.Graphics2D;
import java.util.HashMap;

import zelda.type.game.GamePanel;

public class TileManager {
    
    GamePanel gamepanel;
    DungeonMap2 aktiveMap;
    HashMap<Integer, DungeonMap2> allmaps;
    MapReader mr;
    
 
    public TileManager(GamePanel gamepanel){
        mr = new MapReader(gamepanel);
        this.gamepanel = gamepanel;
        allmaps = new HashMap<>();
        //loadTileImages();
        //loadObjectImages();
        loadAllMaps("Maps2");
        setMapAktive(1);
    }

    /*  
        18 17 16
              13    14 15
        10 09 08 11 12
           06 05 07
              04
           02 01 03
     */
    
    public void loadAllMaps(String d){
        allmaps.put(1,mr.readMap("/" + d +"/map1.txt", -0, -0));
        allmaps.put(2,mr.readMap("/" + d +"/map2.txt", -1, -0));
        allmaps.put(3,mr.readMap("/" + d +"/map3.txt", 1, -0));
        allmaps.put(4,mr.readMap("/" + d +"/map4.txt", 0, -1));
        allmaps.put(5,mr.readMap("/" + d +"/map5.txt", 0, -2));
        allmaps.put(6,mr.readMap("/" + d +"/map6.txt", -1, -2));
        allmaps.put(7,mr.readMap("/" + d +"/map7.txt", 1, -2));
        allmaps.put(8,mr.readMap("/" + d +"/map8.txt", 0, -3));
        allmaps.put(9,mr.readMap("/" + d +"/map9.txt", -1, -3));
        allmaps.put(10,mr.readMap("/" + d +"/map10.txt", -2, -3));
        allmaps.put(11,mr.readMap("/" + d +"/map11.txt", 1, -3));
        allmaps.put(12,mr.readMap("/" + d +"/map12.txt", 2, -3));
        allmaps.put(13,mr.readMap("/" + d +"/map13.txt", 0, -4));
        allmaps.put(14,mr.readMap("/" + d +"/map14.txt", 2, -4));
        allmaps.put(15,mr.readMap("/" + d +"/map15.txt", 3, -4));
        allmaps.put(16,mr.readMap("/" + d +"/map16.txt", 0, -5));
        allmaps.put(17,mr.readMap("/" + d +"/map17.txt", -1, -5));
        allmaps.put(18,mr.readMap("/" + d +"/map18.txt", -2, -5));
    }

    public void setMapAktive(int i){
        aktiveMap = allmaps.get(i);
    }

    public void update(){
        aktiveMap.update();
    }
    public void draw(Graphics2D g2){
        if(aktiveMap != null){
            aktiveMap.draw(g2);
        }
    }

    public void draw2(Graphics2D g2){
        if(aktiveMap != null){
            aktiveMap.draw2(g2);
        }
    }
    /* 
    public DungeonMap loadMap(String path, int px, int py){
        try {
            DungeonMap m = new DungeonMap(gamepanel, px, py);
            InputStream is = getClass().getResourceAsStream(path);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            for(int y = 0; y < gamepanel.getMaxScreenSizePerTileY(); y++){
                String line = br.readLine();
                String[] words = line.split(":");
                for(int x = 0; x < gamepanel.getMaxScreenSizePerTileX(); x++){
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
                        int x;
                        int y;
                        String name;
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                x = 7 * gamepanel.getRealTileSize();
                                y = 0 * gamepanel.getRealTileSize();
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                name = "SwitchDoor1";
                                break;
                            case "DOWN" :
                                x = 7 * gamepanel.getRealTileSize();
                                y = 9 * gamepanel.getRealTileSize();
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                name = "SwitchDoor3";
                                break;
                            case "LEFT" :
                                x = 0 * gamepanel.getRealTileSize();
                                y = (int)(4.5 * gamepanel.getRealTileSize());
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                name = "SwitchDoor4";
                                break;
                            case "RIGHT" :
                                x = 14 * gamepanel.getRealTileSize();
                                y = (int)(4.5 * gamepanel.getRealTileSize());
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                name = "SwitchDoor2";
                                break;
                            default :
                                x = 0;
                                y = 0;
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                name = "SwitchDoor1";
                                break;
                        }
                        int index = Integer.parseInt(words[2]);
                        SwitchDoor d = null;
                        if(index == -1){
                            d = new SwitchDoor(allObjectImages.get(name), new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2), x, y, true, ausrichtung, Integer.parseInt(words[3]), partnerdoorausrichtung);
                        }
                        else{
                            d = new SwitchDoor(allObjectImages.get(name), new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2), x, y, true, m.getBlocks().get(index), ausrichtung, Integer.parseInt(words[3]), partnerdoorausrichtung);
                        }
                        m.addDoor(d);
                    }
                    else if(words[0].equals("keydoor")){
                        int x;
                        int y;
                        String name;
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                x = 7 * gamepanel.getRealTileSize();
                                y = 0 * gamepanel.getRealTileSize();
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                name = "KeyDoor1";
                                break;
                            case "DOWN" :
                                x = 7 * gamepanel.getRealTileSize();
                                y = 9 * gamepanel.getRealTileSize();
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                name = "KeyDoor3";
                                break;
                            case "LEFT" :
                                x = 0 * gamepanel.getRealTileSize();
                                y = (int)(4.5 * gamepanel.getRealTileSize());
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                name = "KeyDoor4";
                                break;
                            case "RIGHT" :
                                x = 14 * gamepanel.getRealTileSize();
                                y = (int)(4.5 * gamepanel.getRealTileSize());
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                name = "KeyDoor2";
                                break;
                            default :
                                x = 0;
                                y = 0;
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                name = "KeyDoor1";
                                break;
                        }
                        KeyDoor d = new KeyDoor(allObjectImages.get(name), new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2), x, y, true, ausrichtung, Integer.parseInt(words[2]), partnerdoorausrichtung);
                        m.addDoor(d);
                    }
                    else if(words[0].equals("bombdoor")){
                        int x;
                        int y;
                        String name;
                        Direction ausrichtung;
                        Direction partnerdoorausrichtung;
                        switch (words[1]) {
                            case "UP" :
                                x = 7 * gamepanel.getRealTileSize();
                                y = 0 * gamepanel.getRealTileSize();
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                name = "BombDoor1";
                                break;
                            case "DOWN" :
                                x = 7 * gamepanel.getRealTileSize();
                                y = 9 * gamepanel.getRealTileSize();
                                ausrichtung = Direction.DOWN;
                                partnerdoorausrichtung = Direction.UP;
                                name = "BombDoor3";
                                break;
                            case "LEFT" :
                                x = 0 * gamepanel.getRealTileSize();
                                y = (int)(4.5 * gamepanel.getRealTileSize());
                                ausrichtung = Direction.LEFT;
                                partnerdoorausrichtung = Direction.RIGHT;
                                name = "BombDoor4";
                                break;
                            case "RIGHT" :
                                x = 14 * gamepanel.getRealTileSize();
                                y = (int)(4.5 * gamepanel.getRealTileSize());
                                ausrichtung = Direction.RIGHT;
                                partnerdoorausrichtung = Direction.LEFT;
                                name = "BombDoor2";
                                break;
                            default :
                                x = 0;
                                y = 0;
                                ausrichtung = Direction.UP;
                                partnerdoorausrichtung = Direction.DOWN;
                                name = "BombDoor1";
                                break;
                        }
                        BombDoor d = new BombDoor(allObjectImages.get(name), new Rectangle(0, 0, gamepanel.getRealTileSize()*2, gamepanel.getRealTileSize()*2), x, y, true, ausrichtung, Integer.parseInt(words[2]), partnerdoorausrichtung);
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
                        Flame i = new Flame(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel);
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
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Slime(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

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
                            i = new Wallmaster(Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), c, gamepanel, firstdirection);
                        }
                        else{
                            i = new Wallmaster(Integer.parseInt(words[2])*gamepanel.getRealTileSize(), Integer.parseInt(words[3])*gamepanel.getRealTileSize(), gamepanel, this, firstdirection);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("bat")){
                        Bat i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else{
                            i = new Bat(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("slimeeasy")){
                        Slimeeasy i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slimeeasy(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Slimeeasy(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slimeeasy(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Slimeeasy(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Slimeeasy(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else{
                            i = new Slimeeasy(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), gamepanel, this);
                        }
                        m.addEnemy(i);
                    }
                    else if(words[0].equals("stalfos")){
                        Stalfos i;
                        Collectible c;
                        if(words[3].equals("Bomb")){
                            c = new BombCollectible(allObjectImages.get("Bomb"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Stalfos(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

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
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 2, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);
                        }
                        else if(words[3].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 1, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

                        }
                        else if(words[3].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), 5, gamepanel);
                            i = new Bokblin(Integer.parseInt(words[1])*gamepanel.getRealTileSize(), Integer.parseInt(words[2])*gamepanel.getRealTileSize(), c, gamepanel);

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
                            i = new Dragon(c, gamepanel);
                        }
                        else if(words[1].equals("heart")){
                            c = new HeartCollectible(allObjectImages.get("HeartFull"), 0, 0, 2, gamepanel);
                            i = new Dragon(c, gamepanel);
                        }
                        else if(words[1].equals("key")){
                            c = new KeyCollectible(allObjectImages.get("Key"), 0, 0, 1, gamepanel);
                            i = new Dragon(c, gamepanel);
                        }
                        else if(words[1].equals("rubin1")){
                            c = new RubinCollectible(allObjectImages.get("Rubin1"),0, 0, 1, gamepanel);
                            i = new Dragon(c, gamepanel);
                        }
                        else if(words[1].equals("rubin5")){
                            c = new RubinCollectible(allObjectImages.get("Rubin5"), 0, 0, 5, gamepanel);
                            i = new Dragon(c, gamepanel);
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
    */
    public GamePanel getGamepanel() {
        return gamepanel;
    }

    public void setGamepanel(GamePanel gamepanel) {
        this.gamepanel = gamepanel;
    }

    public DungeonMap2 getAktiveMap() {
        return aktiveMap;
    }

    public void setAktiveMap(DungeonMap2 aktiveMap) {
        this.aktiveMap = aktiveMap;
    }

    public HashMap<Integer, DungeonMap2> getAllmaps() {
        return allmaps;
    }

    public void setAllmaps(HashMap<Integer, DungeonMap2> allmaps) {
        this.allmaps = allmaps;
    }

    public MapReader getMr() {
        return mr;
    }

    public void setMr(MapReader mr) {
        this.mr = mr;
    }

    

    
}
