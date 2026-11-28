package zelda.type.game.entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import zelda.type.game.GamePanel;
import zelda.type.game.KeyHandler;
import zelda.type.game.enums.Direction;
import zelda.type.game.items.Arrow;
import zelda.type.game.items.Bomb;
import zelda.type.game.items.Bummerang;
import zelda.type.game.items.Collectible;
import zelda.type.game.items.Sword;
import zelda.type.game.items.Triforce;

public class Player extends Entity{
    
    GamePanel gamepanel;
    KeyHandler keyhandler;
    int valueBomb;
    int valueRubies;
    int valueHearts;
    int maxHearts;
    int valueArrows;
    int valueKey;
    BufferedImage rightAttack, leftAttack, downAttack, upAttack, pickUp1, pickUp2;
    BufferedImage rightAttackd, leftAttackd, downAttackd, upAttackd;
    boolean isAttacking;
    boolean isBombing;
    boolean isArrow;
    boolean isBummerang;
    boolean darfattack;
    Sword s;
    int invisible;
    Thread t;
    boolean hasMap;
    boolean hasCompass;
    boolean hasBogen;
    BufferedImage holdItem;
    BufferedImage image;

    public Player (GamePanel gamePanel, KeyHandler keyhandler){
        this.gamepanel = gamePanel;
        this.keyhandler = keyhandler;
        zone = new Rectangle();
        this.setDefaultValues();
        loadPlayerImage();
    }

    public void setDefaultValues(){
        x = (int)(7.5 * gamepanel.getRealTileSize());
        y = (int)(9 * gamepanel.getRealTileSize());
        //x = (int)(gamepanel.getMaxScreenSizeX()/2);
        //y = (int)(gamepanel.getMaxScreenSizeY()/2);
        speed = 4;
        direction = Direction.UP;
        zone.x = (int)gamepanel.getRealTileSize()*2/8;
        zone.y = (int)gamepanel.getRealTileSize()*1/8;
        zone.width = (int)gamepanel.getRealTileSize()*4/8;
        zone.height = (int)gamepanel.getRealTileSize()*7/8;
        valueBomb = 3;
        valueRubies = 0;
        valueHearts = 6;
        maxHearts = 6;
        valueArrows = 0;
        valueKey = 0;
        isAttacking = false;
        isBombing = false;
        isArrow = false;
        isBummerang = false;
        darfattack = true;
        hasBummerang = false;
        hasBogen = false;
        s = new Sword(x, y, 5, gamepanel);
        t = new Thread();
        hasMap = false;
        hasCompass = false;
        holdItem = null;
    }

    public void loadPlayerImage(){
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-up1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-up2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-down1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-down2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-left1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-left2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-right1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-right2.png"));
            rightAttack = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-right-attack.png"));
            leftAttack = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-left-attack.png"));
            upAttack = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-up-attack.png"));
            downAttack = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-down-attack.png"));
            pickUp1 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-pickup.png"));
            pickUp2 = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-pickup2.png"));
            up1d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-up1.png"));
            up2d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-up2.png"));
            down1d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-down1.png"));
            down2d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-down2.png"));
            left1d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-left1.png"));
            left2d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-left2.png"));
            right1d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-right1.png"));
            right2d = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-right2.png"));
            rightAttackd = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-right-attack.png"));
            leftAttackd = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-left-attack.png"));
            upAttackd = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-up-attack.png"));
            downAttackd = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Damage/Link-down-attack.png"));
            image = up1;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void update(){
        if(valueHearts <= 0){
            gamepanel.setPause(true);
            gamepanel.stopSound();
            gamepanel.stopMusic();
            gamepanel.playSound("death");
            Thread tr = new Thread(() -> {
                int timer = 30;
                while(timer != 0){
                    if(image == up1){
                        image = right1;
                    }
                    else if(image == right1){
                        image = down1;
                    }
                    else if(image == down1){
                        image = left1;
                    }
                    else{
                        image = up1;
                    }
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    timer--;
                }
                image = down1;
                while(gamepanel.getIntensity() != 1.0f){
                    gamepanel.setIntensity(gamepanel.getIntensity() + 0.2f);
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    if(gamepanel.getIntensity() == 0.6f){
                        try {
                            image = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/Link-death.png"));
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                try {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    image = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/d1.png"));
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    image = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/d2.png"));
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    image = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/d3.png"));
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    image = ImageIO.read(getClass().getResourceAsStream("/Sprites/Tiles/Dungeon2/Link/d4.png"));
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    image = null;
                    try {
                        Thread.sleep(1600);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    System.exit(0);
                } catch (IOException ex) {
                    System.getLogger(Player.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            });
            tr.start();
        }
        else{
            if(!darfattack && !keyhandler.attackPressed && !keyhandler.bombPressed && !keyhandler.arrowPressed && !keyhandler.bummerangPressed){
                darfattack = true;
            }
            if(keyhandler.anyButtonPressed() && !gamepanel.isPause()){
                if(keyhandler.attackPressed && !isAttacking && darfattack && !isBombing && !isArrow && !isBummerang){
                    darfattack = false;
                    t = new Thread(() -> {
                        s.setX(x);
                        s.setY(y);
                        isAttacking = true;
                        int ausfahren = 2;
                        int einfahren = 2;
                        int halten = 100;
                        switch (direction) {
                            case Direction.UP -> {
                                s.rotate(0);
                                s.setY(y-gamepanel.getRealTileSize()*1/4);
                                while(s.getY() != y-gamepanel.getRealTileSize()*6/8){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setY(s.getY() - 1);
                                    try {
                                        Thread.sleep(ausfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                                try {
                                    Thread.sleep(halten);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                while(s.getY() < y-gamepanel.getRealTileSize()*1/4){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setY(s.getY() + 2);
                                    try {
                                        Thread.sleep(einfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                            case Direction.LEFT -> {
                                s.rotate(270);
                                s.setX(x-gamepanel.getRealTileSize()*1/4);
                                while(s.getX() != x-gamepanel.getRealTileSize()*6/8){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setX(s.getX() - 1);
                                    try {
                                        Thread.sleep(ausfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                                try {
                                    Thread.sleep(halten);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                while(s.getX() < x-gamepanel.getRealTileSize()*1/4){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setX(s.getX() + 2);
                                    try {
                                        Thread.sleep(einfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                            case Direction.RIGHT -> {
                                s.rotate(90);
                                s.setX(x+gamepanel.getRealTileSize()*1/4);
                                while(s.getX() != x+gamepanel.getRealTileSize()*6/8){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setX(s.getX() + 1);
                                    try {
                                        Thread.sleep(ausfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                                try {
                                    Thread.sleep(halten);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                while(s.getX() > x+gamepanel.getRealTileSize()*1/4){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setX(s.getX() - 2);
                                    try {
                                        Thread.sleep(einfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                            case Direction.DOWN -> {
                                s.rotate(180);
                                s.setY(y+gamepanel.getRealTileSize()*1/4);
                                while(s.getY() != y+gamepanel.getRealTileSize()*6/8){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setY(s.getY() + 1);
                                    try {
                                        Thread.sleep(ausfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                                try {
                                    Thread.sleep(halten);
                                } catch (InterruptedException e) {
                                    e.printStackTrace();
                                }
                                while(s.getY() > y+gamepanel.getRealTileSize()*1/4){
                                    gamepanel.getCollisionchecker().checkAllEnemySword(s, this);
                                    s.setY(s.getY() - 2);
                                    try {
                                        Thread.sleep(einfahren);
                                    } catch (InterruptedException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                            default -> s.setImage(s.getImage());
                        }
                        isAttacking = false;
                    });
                    t.start();
                }
                else if(keyhandler.bombPressed && !isAttacking && darfattack && !isBombing && !isArrow && !isBummerang){
                    darfattack = false;
                    t = new Thread(() -> {
                        isBombing = true;
                        int ausfahren = 2;
                        int einfahren = 2;
                        int halten = 100;
                        try {
                            Thread.sleep(ausfahren);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        Bomb bomb = null;
                        switch (direction) {
                            case Direction.UP -> {
                                bomb = new Bomb(x, y-gamepanel.getRealTileSize()*2/3, gamepanel);
                            }
                            case Direction.LEFT -> {
                                bomb = new Bomb(x-gamepanel.getRealTileSize()*2/3, y, gamepanel);
                            }
                            case Direction.RIGHT -> {
                                bomb = new Bomb(x+gamepanel.getRealTileSize()*2/3, y, gamepanel);
                            }
                            case Direction.DOWN -> {
                                bomb = new Bomb(x, y+gamepanel.getRealTileSize()*2/3, gamepanel);
                            }
                            default -> bomb = new Bomb(x, y, gamepanel);
                        }
                        if(valueBomb > 0){
                            gamepanel.getTilemanager().getAktiveMap().addBomb(bomb);
                            valueBomb--;
                        }
                        try {
                            Thread.sleep(halten);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        try {
                            Thread.sleep(einfahren);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        isBombing = false;
                    });
                    t.start();
                }
                else if(keyhandler.arrowPressed && !isAttacking && darfattack && !isBombing && !isArrow && !isBummerang){
                    System.out.println("Starte Arrow");
                    darfattack = false;
                    t = new Thread(() -> {
                        isArrow = true;
                        int ausfahren = 2;
                        int einfahren = 2;
                        int halten = 100;
                        try {
                            Thread.sleep(ausfahren);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        Arrow arrow = null;
                        switch (direction) {
                            case Direction.UP -> {
                                arrow = new Arrow(x, y-gamepanel.getRealTileSize()*2/3, direction, gamepanel);
                            }
                            case Direction.LEFT -> {
                                arrow = new Arrow(x-gamepanel.getRealTileSize()*2/3, y, direction, gamepanel);
                            }
                            case Direction.RIGHT -> {
                                arrow = new Arrow(x+gamepanel.getRealTileSize()*2/3, y, direction, gamepanel);
                            }
                            case Direction.DOWN -> {
                                arrow = new Arrow(x, y+gamepanel.getRealTileSize()*2/3, direction, gamepanel);
                            }
                            default -> arrow = new Arrow(x, y, direction, gamepanel);
                        }
                        if(hasBogen){
                            gamepanel.playSound("bogen");
                            gamepanel.getTilemanager().getAktiveMap().addArrow(arrow);
                        }
                        try {
                            Thread.sleep(halten);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        try {
                            Thread.sleep(einfahren);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        isArrow = false;
                    });
                    t.start();
                }
                else if(keyhandler.bummerangPressed && !isAttacking && darfattack && !isBombing && !isArrow && !isBummerang){
                    System.out.println("Starte Bummerang");
                    darfattack = false;
                    t = new Thread(() -> {
                        isBummerang = true;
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
                        if(keyhandler.numberofactiveButtons() == 2){
                            int distance = 4*gamepanel.getRealTileSize();
                            int realdistance = (int)(distance/Math.sqrt(2));
                            if(keyhandler.upPressed && keyhandler.leftPressed){
                                bummerang = new Bummerang(x-gamepanel.getRealTileSize()*2/3, y-gamepanel.getRealTileSize()*2/3, x-realdistance, y-realdistance, this, gamepanel);
                            }
                            else if(keyhandler.upPressed && keyhandler.rightPressed){
                                bummerang = new Bummerang(x+gamepanel.getRealTileSize()*2/3, y-gamepanel.getRealTileSize()*2/3, x+realdistance, y-realdistance, this, gamepanel);
                            }
                            else if(keyhandler.downPressed && keyhandler.leftPressed){
                                bummerang = new Bummerang(x-gamepanel.getRealTileSize()*2/3, y+gamepanel.getRealTileSize()*2/3, x-realdistance, y+realdistance, this, gamepanel);
                            }
                            else if(keyhandler.downPressed && keyhandler.rightPressed){
                                bummerang = new Bummerang(x+gamepanel.getRealTileSize()*2/3, y+gamepanel.getRealTileSize()*2/3, x+realdistance, y+realdistance, this, gamepanel);
                            }
                        }
                        if (hasBummerang) {
                            gamepanel.getTilemanager().getAktiveMap().addBummerang(bummerang);
                            hasBummerang = false;
                        }
                        try {
                            Thread.sleep(halten + einfahren);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        isBummerang = false;
                    });
                    t.start();
                }
                if(!isAttacking && !isBombing && !isArrow && !isBummerang){
                    if(keyhandler.upPressed){
                    y -= speed;
                    direction = Direction.UP;
                    }
                    if(keyhandler.leftPressed){
                        x -= speed;
                        direction = Direction.LEFT;
                    }
                    if(keyhandler.rightPressed){
                        x += speed;
                        direction = Direction.RIGHT;
                    }
                    if(keyhandler.downPressed){
                        y += speed;
                        direction = Direction.DOWN;
                    }
                    spriteCounter++;
                    if(spriteCounter == 10){
                        spriteCounter = 0;
                        spriteNumber = (spriteNumber + 1)%spriteNumberMax;
                    }
                }
                collisionOn = false;
                collisionOn = gamepanel.getCollisionchecker().checkAllTiles(this);
                boolean collisionOn2 = gamepanel.getCollisionchecker().checkAllBlocks(this);
                gamepanel.getCollisionchecker().checkAllItems(this);
                if(collisionOn || collisionOn2){
                    System.out.println("Collision");
                }
                int entrance = gamepanel.getCollisionchecker().checkAllEntrances(this);
                if(entrance != 0){
                    if(gamepanel.getTilemanager().getAktiveMap() == gamepanel.getTilemanager().getAllmaps().get(18)){
                        gamepanel.playSound("enteringTreppe");
                    }
                    if(!gamepanel.getTilemanager().getAktiveMap().getBummerangs().isEmpty()){
                        for(Bummerang b : gamepanel.getTilemanager().getAktiveMap().getBummerangs()){
                            if(b.getTarget() instanceof Player){
                                hasBummerang = true;
                            }
                        }
                    }
                    gamepanel.getTilemanager().setAktiveMap(gamepanel.getTilemanager().getAllmaps().get(entrance));
                    if(gamepanel.getTilemanager().getAktiveMap() == gamepanel.getTilemanager().getAllmaps().get(18)){
                        gamepanel.playSound("enteringTreppe");
                    }
                    if(x < gamepanel.getMaxScreenSizeX()*1/4 && y < gamepanel.getMaxScreenSizeY()*1/4){
                        x = 7*gamepanel.getRealTileSize();
                        y = 5*gamepanel.getRealTileSize();
                        direction = Direction.LEFT;
                    }
                    else if(x > gamepanel.getMaxScreenSizeX()*3/4){
                        x = gamepanel.getRealTileSize();
                        System.out.println("Go Right");
                        direction = Direction.RIGHT;
                    }
                    else if(x < gamepanel.getMaxScreenSizeX()*1/4){
                        x = gamepanel.getMaxScreenSizeX()-2*gamepanel.getRealTileSize();
                        System.out.println("Go Left");
                        direction = Direction.LEFT;
                    }
                    else if (y < gamepanel.getMaxScreenSizeY()*1/4) {
                        y = gamepanel.getMaxScreenSizeY()-2*gamepanel.getRealTileSize();
                        System.out.println("Go Up");
                        direction = Direction.UP;
                    }
                    else if (y > gamepanel.getMaxScreenSizeY()*3/4) {
                        y = gamepanel.getRealTileSize();
                        System.out.println("Go Down");
                        direction = Direction.DOWN;
                    }
                    else{
                        x = 3*gamepanel.getRealTileSize();
                        y = 1*gamepanel.getRealTileSize();
                        direction = Direction.DOWN;
                    }
                }
            }
            boolean hit = gamepanel.getCollisionchecker().checkAllPlayerEnemy(this);
            if(hit){
                invisible = 30;
                if(t.isAlive()) t.interrupt();
                isAttacking = false;
                isBombing = false;
                isArrow = false;
                isBummerang = false;

            }
            if(invisible > 0){
            invisible--;
        }
        }
    }
    public void draw(Graphics2D g2){
        if(!gamepanel.isPause()){
            if(isAttacking || isBombing || isArrow || isBummerang){
                switch (direction) {
                    case Direction.UP -> {
                        image = upAttack;
                        if(invisible > 0 && invisible%2==0){
                            image = upAttackd;
                        }
                    }
                    case Direction.LEFT -> {
                        image = leftAttack;
                        if(invisible > 0 && invisible%2==0){
                            image = leftAttackd;
                        }
                    }
                    case Direction.RIGHT -> {
                        image = rightAttack;
                        if(invisible > 0 && invisible%2==0){
                            image = rightAttackd;
                        }
                    }
                    case Direction.DOWN -> {
                        image = downAttack;
                        if(invisible > 0 && invisible%2==0){
                            image = downAttackd;
                        }
                    }
                    default -> image = null;
                }
                if (isAttacking && !isBombing && !isArrow && !isBummerang) {
                    g2.drawImage(s.getImage(), s.getX(), s.getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                    if(gamepanel.isZoneanzeigen()){
                        g2.setColor(new Color(255, 255, 0));
                        g2.fillRect(s.getX() + (int)s.getZone().getX(), s.getY() + (int)s.getZone().getY(), (int)s.getZone().getWidth(), (int)s.getZone().getHeight());
                        g2.setColor(new Color(50, 50, 50));
                    }
                }
                else if (isArrow && hasBogen) {
                    switch (direction) {
                        case Direction.UP -> {
                            BufferedImage ima = gamepanel.getTilemanager().getMr().getImage("Bogen");
                            double rads = Math.toRadians(90*3);
                            AffineTransform tx = new AffineTransform();
                            tx.rotate(rads, ima.getWidth()/2, ima.getHeight()/2);
                            AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
                            ima = op.filter(ima, null);
                            g2.drawImage(ima, getX(), getY()-gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);

                        }
                        case Direction.LEFT -> {
                            BufferedImage ima = gamepanel.getTilemanager().getMr().getImage("Bogen");
                            double rads = Math.toRadians(180);
                            AffineTransform tx = new AffineTransform();
                            tx.rotate(rads, ima.getWidth()/2, ima.getHeight()/2);
                            AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
                            ima = op.filter(ima, null);
                            g2.drawImage(ima, getX()-gamepanel.getRealTileSize()*1/2, getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);

                        }
                        case Direction.RIGHT -> {
                            g2.drawImage(gamepanel.getTilemanager().getMr().getImage("Bogen"), getX()+gamepanel.getRealTileSize()*1/2, getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);

                        }
                        case Direction.DOWN -> {
                            BufferedImage ima = gamepanel.getTilemanager().getMr().getImage("Bogen");
                            double rads = Math.toRadians(90);
                            AffineTransform tx = new AffineTransform();
                            tx.rotate(rads, ima.getWidth()/2, ima.getHeight()/2);
                            AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_BILINEAR);
                            ima = op.filter(ima, null);
                            g2.drawImage(ima, getX(), getY()+gamepanel.getRealTileSize()*1/2, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);

                        }
                        default -> g2.drawImage(gamepanel.getTilemanager().getMr().getImage("Bogen") , getX(), getY(), gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
                    }
                }
            }
            else if(!keyhandler.anyRunButtonPressed()){
                switch (direction) {
                    case Direction.UP -> {
                        image = up1;
                        if(invisible > 0 && invisible%2==0){
                            image = up1d;
                        }
                    }
                    case Direction.LEFT -> {
                        image = left1;
                        if(invisible > 0 && invisible%2==0){
                            image = left1d;
                        }
                    }
                    case Direction.RIGHT -> {
                        image = right1;
                        if(invisible > 0 && invisible%2==0){
                            image = right1d;
                        }
                    }
                    case Direction.DOWN -> {
                        image = down1;
                        if(invisible > 0 && invisible%2==0){
                            image = down1d;
                        }
                    }
                    default -> image = null;
                }
            }
            else{
            switch (direction) {
                case Direction.UP -> {
                    if(spriteNumber == 0){
                        image = up1;
                        if(invisible > 0 && invisible%2==0){
                            image = up1d;
                        }
                    }
                    else if(spriteNumber == 1){
                        image = up2;
                        if(invisible > 0 && invisible%2==0){
                            image = up2d;
                        }
                    }
                }
                case Direction.LEFT -> {
                    if(spriteNumber == 0){
                        image = left1;
                        if(invisible > 0 && invisible%2==0){
                            image = left1d;
                        }
                    }
                    else if(spriteNumber == 1){
                        image = left2;
                        if(invisible > 0 && invisible%2==0){
                            image = left2d;
                        }
                    }
                }
                case Direction.RIGHT -> {
                    if(spriteNumber == 0){
                        image = right1;
                        if(invisible > 0 && invisible%2==0){
                            image = right1d;
                        }
                    }
                    else if(spriteNumber == 1){
                        image = right2;
                        if(invisible > 0 && invisible%2==0){
                            image = right2d;
                        }
                    }
                }
                case Direction.DOWN -> {
                    if(spriteNumber == 0){
                        image = down1;
                        if(invisible > 0 && invisible%2==0){
                            image = down1d;
                        }
                    }
                    else if(spriteNumber == 1){
                        image = down2;
                        if(invisible > 0 && invisible%2==0){
                            image = down2d;
                        }
                    }
                }
                default -> image = null;
            }
        }
        }
        if(image != null){
            g2.drawImage(image, x, y, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
            if(gamepanel.isZoneanzeigen()) {
                g2.fillRect(x + (int)zone.getX(), y + (int)zone.getY(), (int)zone.getWidth(), (int)zone.getHeight());
                int realEX = (int)((getX() + getZone().getX()) + ((getX() + getZone().getX()+getZone().getWidth())-(getX() + getZone().getX()))/2);
                int realEY = (int)((getY() + getZone().getY()) + ((getY() + getZone().getY()+getZone().getHeight())-(getY() + getZone().getY()))/2);
                g2.setColor(new Color(255, 255, 255));
                g2.fillRect(realEX, realEY, 1, 1);
            }
        }
        if(holdItem != null){
            BufferedImage tri;
            tri = holdItem;
            g2.drawImage(tri, x, y-tri.getHeight()*2-5, gamepanel.getRealTileSize(), gamepanel.getRealTileSize(), null);
        }
        
    }

    public void getTriforce(Triforce triforce){
        gamepanel.stopMusic();
        gamepanel.playSound("item");
        //gamepanel.playSound("item");
        BufferedImage i = triforce.getImage();
        Thread tr = new Thread(() -> {
            x = triforce.getX();
            y = triforce.getY()+10;
            image = pickUp2;
            holdItem = i;
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.exit(0);
        });
        tr.start();
        gamepanel.setPause(true);
    }
    public void getItem(Collectible triforce){
        BufferedImage i = triforce.getImage();
        Thread tr = new Thread(() -> {
            gamepanel.setPause(true);
            x = triforce.getX();
            y = triforce.getY();
            image = pickUp1;
            holdItem = i;
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            holdItem = null;
            gamepanel.setPause(false);
        });
        tr.start();
    }

    public int getValueBomb() {
        return valueBomb;
    }

    public void setValueBomb(int valueBomb) {
        this.valueBomb = valueBomb;
    }

    public void addBomb(int v){
        valueBomb+=v;
        if(valueBomb > 30){
            valueBomb = 30;
        }
    }

    public void removeBomb(int v){
        valueBomb-=v;
        if(valueBomb < 0){
            valueBomb = 0;
        }
    }

    public int getValueRubies() {
        return valueRubies;
    }

    public void setValueRubies(int valueRubies) {
        this.valueRubies = valueRubies;
    }

    public void addRubie(int v){
        valueRubies+=v;
        if(valueRubies > 99){
            valueRubies = 30;
        }
    }

    public void removeRubies(int v){
        valueRubies-=v;
        if(valueRubies < 0){
            valueRubies = 0;
        }
    }

    public int getValueHearts() {
        return valueHearts;
    }

    public void setValueHearts(int valueHearts) {
        this.valueHearts = valueHearts;
    }

    public void addHeart(int v){
        System.out.println("heartadded");
        valueHearts+=v;
        if(valueHearts > maxHearts){
            valueHearts = maxHearts;
        }
    }

    public void removeHeart(int v){
        valueHearts-=v;
        if(valueHearts < 0){
            valueHearts = 0;
        }
        gamepanel.playSound("linkdamage");

    }

    public int getValueArrows() {
        return valueArrows;
    }

    public void setValueArrows(int valueArrows) {
        this.valueArrows = valueArrows;
    }

    public void addArrow(int v){
        valueArrows+=v;
        if(valueArrows > 50){
            valueArrows = 50;
        }
    }

    public void removeArrow(int v){
        valueArrows-=v;
        if(valueArrows < 0){
            valueArrows = 0;
        }
    }

    public int getValueKey() {
        return valueKey;
    }

    public void setValueKey(int valueKey) {
        this.valueKey = valueKey;
    }

    public void addKey(int v){
        valueKey+=v;
        if(valueKey > 99){
            valueKey = 99;
        }
    }

    public void removeKey(int v){
        valueKey-=v;
        if(valueKey < 0){
            valueKey = 0;
        }
    }

    public int getMaxHearts() {
        return maxHearts;
    }

    public void setMaxHearts(int maxHearts) {
        this.maxHearts = maxHearts;
    }
    public void addMaxHearts(int m){
        this.maxHearts+=m;
    }

    public BufferedImage getRightAttack() {
        return rightAttack;
    }

    public void setRightAttack(BufferedImage rightAttack) {
        this.rightAttack = rightAttack;
    }

    public BufferedImage getLeftAttack() {
        return leftAttack;
    }

    public void setLeftAttack(BufferedImage leftAttack) {
        this.leftAttack = leftAttack;
    }

    public BufferedImage getDownAttack() {
        return downAttack;
    }

    public void setDownAttack(BufferedImage downAttack) {
        this.downAttack = downAttack;
    }

    public BufferedImage getUpAttack() {
        return upAttack;
    }

    public void setUpAttack(BufferedImage upAttack) {
        this.upAttack = upAttack;
    }

    public BufferedImage getPickUp1() {
        return pickUp1;
    }

    public void setPickUp1(BufferedImage pickUp1) {
        this.pickUp1 = pickUp1;
    }

    public BufferedImage getPickUp2() {
        return pickUp2;
    }

    public void setPickUp2(BufferedImage pickUp2) {
        this.pickUp2 = pickUp2;
    }

    public boolean isAttacking() {
        return isAttacking;
    }

    public void setAttacking(boolean isAttacking) {
        this.isAttacking = isAttacking;
    }

    public boolean isDarfattack() {
        return darfattack;
    }

    public void setDarfattack(boolean darfattack) {
        this.darfattack = darfattack;
    }

    public Sword getS() {
        return s;
    }

    public void setS(Sword s) {
        this.s = s;
    }

    public int getInvisible() {
        return invisible;
    }

    public void setInvisible(int invisible) {
        this.invisible = invisible;
    }

    public BufferedImage getRightAttackd() {
        return rightAttackd;
    }

    public void setRightAttackd(BufferedImage rightAttackd) {
        this.rightAttackd = rightAttackd;
    }

    public BufferedImage getLeftAttackd() {
        return leftAttackd;
    }

    public void setLeftAttackd(BufferedImage leftAttackd) {
        this.leftAttackd = leftAttackd;
    }

    public BufferedImage getDownAttackd() {
        return downAttackd;
    }

    public void setDownAttackd(BufferedImage downAttackd) {
        this.downAttackd = downAttackd;
    }

    public BufferedImage getUpAttackd() {
        return upAttackd;
    }

    public void setUpAttackd(BufferedImage upAttackd) {
        this.upAttackd = upAttackd;
    }

    public boolean isBombing() {
        return isBombing;
    }

    public void setBombing(boolean isBombing) {
        this.isBombing = isBombing;
    }

    public boolean isArrow() {
        return isArrow;
    }

    public void setArrow(boolean isArrow) {
        this.isArrow = isArrow;
    }

    public boolean isBummerang() {
        return isBummerang;
    }

    public void setBummerang(boolean isBummerang) {
        this.isBummerang = isBummerang;
    }

    public Thread getT() {
        return t;
    }

    public void setT(Thread t) {
        this.t = t;
    }

    public boolean isHasMap() {
        return hasMap;
    }

    public void setHasMap(boolean hasMap) {
        this.hasMap = hasMap;
    }

    public boolean isHasCompass() {
        return hasCompass;
    }

    public void setHasCompass(boolean hasCompass) {
        this.hasCompass = hasCompass;
    }

    public boolean isHasBogen() {
        return hasBogen;
    }

    public void setHasBogen(boolean hasBogen) {
        this.hasBogen = hasBogen;
    }

    

    

    
}
