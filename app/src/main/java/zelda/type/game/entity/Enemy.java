package zelda.type.game.entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;

import zelda.type.game.items.Collectible;
import zelda.type.game.tiles.MapReader;

public abstract class Enemy extends Entity{
    int health;
    HashMap<String, BufferedImage> images;
    Collectible drop;
    int damage;
    BufferedImage image;
    Rectangle damagezone;
    ArrayList<BufferedImage> deathImages;
    int state;
    int statedauer;
    int nextstate;
    int invisible;
    int stunned;
    MapReader mr;


    public Enemy(int x, int y, Collectible drop, int damage, int health, MapReader mr){
        this.x = x;
        this.y = y;
        images = new HashMap<>();
        this.drop = drop;
        this.damage = damage;
        this.health = health;
        this.mr = mr;
        zone = new Rectangle(0, 0, 0, 0);
        damagezone = new Rectangle(0, 0, 0, 0);
        deathImages = new ArrayList<>();
        invisible = 0;
        deathImages.add(mr.getImage("death1"));
        deathImages.add(mr.getImage("death2"));
        deathImages.add(mr.getImage("death3"));
        deathImages.add(mr.getImage("death4"));
        state = 0;
        statedauer = 0;
        nextstate = 0;
        stunned = 0;
        
    }

    protected void deathanimation(){
        if(statedauer >= 15){
            state = 10;
        }
        else if(statedauer >= 12){
            image = deathImages.get(3);
        }
        else if(statedauer >= 7){
            image = deathImages.get(2);
        }
        else if(statedauer >= 3){
            image = deathImages.get(1);
        }
        else if(statedauer >= 0){
            image = deathImages.get(0);
        }
    }

    public abstract void update();

    public abstract void draw(Graphics2D g2);

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public HashMap<String, BufferedImage> getImages() {
        return images;
    }

    public void setImages(HashMap<String, BufferedImage> images) {
        this.images = images;
    }

    public Collectible getDrop() {
        return drop;
    }

    public void setDrop(Collectible drop) {
        this.drop = drop;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public BufferedImage getImage(){
        return image;
    }

    public void setImage(BufferedImage image){
        this.image = image;
    }

    public Rectangle getZone() {
        return zone;
    }

    public void setZone(Rectangle zone) {
        this.zone = zone;
    }

    public Rectangle getDamagezone() {
        return damagezone;
    }

    public void setDamagezone(Rectangle damagezone) {
        this.damagezone = damagezone;
    }

    public ArrayList<BufferedImage> getDeathImages() {
        return deathImages;
    }

    public void setDeathImages(ArrayList<BufferedImage> deathImages) {
        this.deathImages = deathImages;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public int getStatedauer() {
        return statedauer;
    }

    public void setStatedauer(int statedauer) {
        this.statedauer = statedauer;
    }

    public int getNextstate() {
        return nextstate;
    }

    public void setNextstate(int nextstate) {
        this.nextstate = nextstate;
    }

    public int getInvisible() {
        return invisible;
    }

    public void setInvisible(int invisible) {
        this.invisible = invisible;
    }

    public int getStunned() {
        return stunned;
    }

    public void setStunned(int stunned) {
        this.stunned = stunned;
    }



    

}
