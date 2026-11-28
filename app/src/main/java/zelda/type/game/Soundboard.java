package zelda.type.game;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Soundboard {
    Clip clip;
    HashMap<String, URL> urls;

    public Soundboard(){
        urls = new HashMap<>();
        urls.put("mysterySolved", getClass().getResource("/sound2/puzzlesolved1.wav"));
        urls.put("bomb", getClass().getResource("/sound2/bomb.wav"));
        urls.put("death", getClass().getResource("/sound2/gameover.wav"));
        urls.put("enemy Drop", getClass().getResource("/sound2/enemydeath.wav"));
        urls.put("enemydamage1", getClass().getResource("/sound2/enemydamage3.wav"));
        urls.put("enemydamage2", getClass().getResource("/sound2/enemydamage4.wav"));
        urls.put("enteringTreppe", getClass().getResource("/sound2/entering.wav"));
        urls.put("fairy", getClass().getResource("/sound2/collected4.wav"));
        urls.put("fireball", getClass().getResource("/sound2/schussBoss.wav"));
        urls.put("heart", getClass().getResource("/sound2/hearth.wav"));
        urls.put("heartcontainer", getClass().getResource("/sound2/hearthcontainer.wav"));
        urls.put("item", getClass().getResource("/sound2/collected3.wav"));
        urls.put("rubin1", getClass().getResource("/sound2/collected2.wav"));
        urls.put("rubin5", getClass().getResource("/sound2/collected2.wav"));
        urls.put("map", getClass().getResource("/sound2/collected1.wav"));
        urls.put("stunned", getClass().getResource("/sound2/stunned.wav"));
        urls.put("words", getClass().getResource("/sound2/collected2.wav"));
        urls.put("linkdamage", getClass().getResource("/sound2/damage.wav"));
        urls.put("bogen", getClass().getResource("/sound2/bow.wav"));
        urls.put("enemydeath", getClass().getResource("/sound2/enemydeath.wav"));
        urls.put("wurf", getClass().getResource("/sound2/wurf.wav"));
        urls.put("schussBoss", getClass().getResource("/sound2/schussBoss.wav"));

    }

    public void setSound(String d){
        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(urls.get(d));
            clip = AudioSystem.getClip();
            clip.open(ais);
        } catch (UnsupportedAudioFileException | IOException  | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    public void play(){
        System.out.println("playSound");
        if(clip.isActive()){
            clip.stop();
        }
        if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float reductionInDecibels = -15.0f;
            gainControl.setValue(reductionInDecibels);
        }
        clip.start();
    }

    public void loop(){
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }
    public void stop(){
        clip.stop();
    }
}
