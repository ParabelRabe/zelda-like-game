package zelda.type.game;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.io.File;
import java.io.IOException;

import javax.swing.JPanel;

import zelda.type.game.entity.Player;
import zelda.type.game.tiles.TileManager;

public class GamePanel extends JPanel implements Runnable{

    final int tileSize = 16;
    final int tileMultiplator = 3;
    final int realTileSize = tileSize * tileMultiplator;
    final int maxScreenSizePerTileX = 16;
    final int maxScreenSizePerTileY = 11;
    final int maxScreenSizeX = maxScreenSizePerTileX * realTileSize;
    final int maxScreenSizeY = maxScreenSizePerTileY * realTileSize;
    KeyHandler keyhandler = new KeyHandler();
    boolean pause;
    CollisionChecker collisionchecker = new CollisionChecker(this);
    Thread gameThread;
    TileManager tilemanager = new TileManager(this);
    Soundboard sb = new Soundboard();
    Soundboard sbmusic = new Soundboard();
    boolean zoneanzeigen = false;
    int toon;
    boolean on;
    Player player = new Player(this, keyhandler);
    float intensity;

    int FPS = 60;
    public GamePanel(){
        this.setPreferredSize(new Dimension(maxScreenSizeX, maxScreenSizeY));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyhandler);
        this.setFocusable(true);
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void reset(){
        collisionchecker = new CollisionChecker(this);
        tilemanager = new TileManager(this);
        player = new Player(this, keyhandler);
        this.setPreferredSize(new Dimension(maxScreenSizeX, maxScreenSizeY));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyhandler);
        this.setFocusable(true);
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        long currentTime;
        double delta = 0;
        double drawInterval = 1000000000/FPS;
        long lastTime = System.nanoTime();
        long timer = 0;
        int drawCount = 0;
        pause = false;
        toon = 0;
        on = false;
        intensity = 0.0f;
        playMusic("dungeonOriginal");

        while(gameThread != null){
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            timer += (currentTime - lastTime);
            lastTime = currentTime;
            if(delta >= 1){
                delta--;
                update();
                repaint();
                drawCount++;
            }
            if(timer >= 1000000000){
                System.out.println("FPS: " + drawCount);
                drawCount = 0;
                timer = 0;
            }

        }
    }

    public void update(){
        if(!pause)tilemanager.update();
        if(!pause)player.update();
        tilemanager.getAktiveMap().checkDoors();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        try {
            File fontFile = new File("C:\\Users\\MiniCoopa\\Desktop\\Creation\\zelda-type-game\\app\\src\\main\\resources\\font\\the-legend-of-zelda-nes.otf");
            Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            g2.setFont(pixelFont.deriveFont(25f));
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        tilemanager.draw(g2);
        player.draw(g2);
        tilemanager.draw2(g2);
        drawMenu(g2);
        if (player.getValueHearts() == 0) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
            g2.setColor(new Color(255,0,0));
            g2.fillRect(0, 0, maxScreenSizeX, maxScreenSizeY);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, intensity));
            g2.setColor(new Color(0,0,0));
            g2.fillRect(0, 0, maxScreenSizeX, maxScreenSizeY);
            player.draw(g2);
            g2.setColor(new Color(50,50,50));
        }
        g2.dispose();
    }

    public void drawMenu(Graphics g2){
        //System.out.println("drawHearts" + player.getValueHearts());
        int h = player.getValueHearts();
        int max = player.getMaxHearts();
        int anzahlfull = h/2;
        int anzahlhalf = h%2;
        int anzahlempty = (max-h)/2;
        int x = 0;
        int y = 0;
        for(int i = 0; i < anzahlfull; i++){
            g2.drawImage(tilemanager.getMr().getImage("HeartFull"), x, y, getRealTileSize(), getRealTileSize(), null);
            x += realTileSize/2;
        }
        for(int i = 0; i < anzahlhalf; i++){
            g2.drawImage(tilemanager.getMr().getImage("HeartHalf"), x, y, getRealTileSize(), getRealTileSize(), null);
            x += realTileSize/2;
        }
        for(int i = 0; i < anzahlempty; i++){
            g2.drawImage(tilemanager.getMr().getImage("HeartEmpty"), x, y, getRealTileSize(), getRealTileSize(), null);
            x += realTileSize/2;
        }
        x += realTileSize;
        y = realTileSize*5/8;
        g2.setColor(new Color(157, 179, 10));
        String sonderzeichen = "\u0394";
        g2.drawString(sonderzeichen+ "x" + Integer.toString(player.getValueRubies()), x, y);
        x += realTileSize*2;
        g2.setColor(new Color(40, 0, 165));
        sonderzeichen = "\u0395";
        g2.drawString(sonderzeichen+ "x" + Integer.toString(player.getValueBomb()), x, y);
        x += realTileSize*2;
        g2.setColor(new Color(231, 156, 33));
        sonderzeichen = "\u0393";
        g2.drawString(sonderzeichen+ "x" + Integer.toString(player.getValueKey()), x, y);
        y = 5;
        x = 13*realTileSize;
        int mu = 4;
        if(player.isHasMap())g2.drawImage(tilemanager.getMr().getImage("dungeonmap"), x, y, tilemanager.getMr().getImage("dungeonmap").getWidth()*mu, tilemanager.getMr().getImage("dungeonmap").getHeight()*mu, null);
        if(player.isHasCompass()){
            g2.drawImage(tilemanager.getMr().getImage("triforcepoint"), x, y, tilemanager.getMr().getImage("triforcepoint").getWidth()*mu, tilemanager.getMr().getImage("triforcepoint").getHeight()*mu, null);
            if(toon%16 == 0){
                if(on == true){
                    on = false;
                }
                else{
                    on = true;
                }
            }
            if(on)g2.drawImage(tilemanager.getMr().getImage("playerpoint"), x+ tilemanager.getAktiveMap().getPlayerpointerX()*4*mu, y+tilemanager.getAktiveMap().getPlayerpointerY()*3*mu, tilemanager.getMr().getImage("playerpoint").getWidth()*mu, tilemanager.getMr().getImage("playerpoint").getHeight()*mu, null);
            toon++;
        }
        mu = 2;
        y = 0;
        x = (int)9.1*realTileSize;
        g2.drawImage(tilemanager.getMr().getImage("Left"), x, y, tilemanager.getMr().getImage("Left").getWidth()*mu, tilemanager.getMr().getImage("Left").getHeight()*mu, null);
        if(!player.isAttacking())g2.drawImage(tilemanager.getMr().getImage("SwordUI"), x, y, tilemanager.getMr().getImage("SwordUI").getWidth()*mu, tilemanager.getMr().getImage("SwordUI").getHeight()*mu, null);
        x += realTileSize;
        g2.drawImage(tilemanager.getMr().getImage("Up"), x, y, tilemanager.getMr().getImage("Up").getWidth()*mu, tilemanager.getMr().getImage("Up").getHeight()*mu, null);
        if(!player.isArrow() && player.isHasBogen())g2.drawImage(tilemanager.getMr().getImage("ArrowUI"), x, y, tilemanager.getMr().getImage("ArrowUI").getWidth()*mu, tilemanager.getMr().getImage("ArrowUI").getHeight()*mu, null);
        x += realTileSize;
        g2.drawImage(tilemanager.getMr().getImage("Down"), x, y, tilemanager.getMr().getImage("Down").getWidth()*mu, tilemanager.getMr().getImage("Down").getHeight()*mu, null);
        if(player.isHasBummerang())g2.drawImage(tilemanager.getMr().getImage("BummerangUI"), x, y, tilemanager.getMr().getImage("BummerangUI").getWidth()*mu, tilemanager.getMr().getImage("BummerangUI").getHeight()*mu, null);
        x += realTileSize;
        g2.drawImage(tilemanager.getMr().getImage("Right"), x, y, tilemanager.getMr().getImage("Right").getWidth()*mu, tilemanager.getMr().getImage("Right").getHeight()*mu, null);
        if(!player.isBombing() && player.getValueBomb() > 0)g2.drawImage(tilemanager.getMr().getImage("BombUI"), x, y, tilemanager.getMr().getImage("BombUI").getWidth()*mu, tilemanager.getMr().getImage("BombUI").getHeight()*mu, null);


    }

    public void playMusic(String d){
        //sbmusic.setSound(d);
        //sbmusic.play();
        //sbmusic.loop();
    }

    public void stopMusic(){
        //sbmusic.stop();
    }

    public void playSound(String d){
        sb.setSound(d);
        sb.play();
    }

    public void stopSound(){
        sb.stop();
    }

    public int getTileSize() {
        return tileSize;
    }

    public int getTileMultiplator() {
        return tileMultiplator;
    }

    public int getRealTileSize() {
        return realTileSize;
    }

    public int getMaxScreenSizePerTileX() {
        return maxScreenSizePerTileX;
    }

    public int getMaxScreenSizePerTileY() {
        return maxScreenSizePerTileY;
    }

    public int getMaxScreenSizeX() {
        return maxScreenSizeX;
    }

    public int getMaxScreenSizeY() {
        return maxScreenSizeY;
    }

    public KeyHandler getKeyhandler() {
        return keyhandler;
    }

    public void setKeyhandler(KeyHandler keyhandler) {
        this.keyhandler = keyhandler;
    }

    public Thread getGameThread() {
        return gameThread;
    }

    public void setGameThread(Thread gameThread) {
        this.gameThread = gameThread;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getFPS() {
        return FPS;
    }

    public void setFPS(int fPS) {
        FPS = fPS;
    }

    public CollisionChecker getCollisionchecker() {
        return collisionchecker;
    }

    public void setCollisionchecker(CollisionChecker collisionchecker) {
        this.collisionchecker = collisionchecker;
    }

    public TileManager getTilemanager() {
        return tilemanager;
    }

    public void setTilemanager(TileManager tilemanager) {
        this.tilemanager = tilemanager;
    }

    public boolean isZoneanzeigen() {
        return zoneanzeigen;
    }

    public void setZoneanzeigen(boolean zoneanzeigen) {
        this.zoneanzeigen = zoneanzeigen;
    }

    public boolean isPause() {
        return pause;
    }

    public void setPause(boolean pause) {
        this.pause = pause;
    }

    public int getToon() {
        return toon;
    }

    public void setToon(int toon) {
        this.toon = toon;
    }

    public boolean isOn() {
        return on;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public float getIntensity() {
        return intensity;
    }

    public void setIntensity(float intensity) {
        this.intensity = intensity;
        if(this.intensity > 1.0f){
            this.intensity = 1.0f;
        }
    }

    public Soundboard getSb() {
        return sb;
    }

    public void setSb(Soundboard sb) {
        this.sb = sb;
    }

    public Soundboard getSbmusic() {
        return sbmusic;
    }

    public void setSbmusic(Soundboard sbmusic) {
        this.sbmusic = sbmusic;
    }

    
    

    
}
