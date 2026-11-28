package zelda.type.game.roomobjects;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

import zelda.type.game.GamePanel;

public class Text {
    
    String text;
    String actText;
    int i;
    GamePanel gamepanel;
    int zaehler;

    public Text(String text, GamePanel gamepanel){
        this.text = text;
        this.actText = "";
        i = 0;
        this.gamepanel = gamepanel;
        this.text = text.replace("\\n", "\n");
        zaehler = 0;
    }

    public void update(){
        if(zaehler%2 == 0){
            if(i < text.length()){
                actText = actText + text.charAt(i);
            }
            i++;                        
        }
        zaehler++;
    }

    public void draw(Graphics2D g2){
        if(!actText.equals(text)){
            System.out.println(actText);
            if(actText.length()%2==0)gamepanel.playSound("words");
            else gamepanel.playSound("heart");
        }
        g2.setColor(new Color(255, 255, 255));
        String[] lines = actText.split("\n");
        int y = 3*gamepanel.getRealTileSize();

        for(String line : lines){
            FontMetrics metrics = g2.getFontMetrics();
            int w = metrics.stringWidth(line);
            g2.drawString(line, gamepanel.getMaxScreenSizeX()/2 - w/2, y);
            y += gamepanel.getRealTileSize()* 2/3;
        }
        g2.setColor(new Color(50));
    }
}
