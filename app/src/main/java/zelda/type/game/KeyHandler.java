package zelda.type.game;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{

    public boolean upPressed, rightPressed, leftPressed, downPressed, attackPressed, bombPressed, arrowPressed, bummerangPressed;
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if(code == KeyEvent.VK_W){
            upPressed = true;
        }
        else if(code == KeyEvent.VK_A){
            leftPressed = true;
        }
        else if(code == KeyEvent.VK_D){
            rightPressed = true;
        }
        else if(code == KeyEvent.VK_S){
            downPressed = true;
        }
        else if(code == KeyEvent.VK_LEFT){
            attackPressed = true;
        }
        else if(code == KeyEvent.VK_RIGHT){
            bombPressed = true;
        }
        else if(code == KeyEvent.VK_UP){
            arrowPressed = true;
        }
        else if(code == KeyEvent.VK_DOWN){
            bummerangPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if(code == KeyEvent.VK_W){
            upPressed = false;
        }
        else if(code == KeyEvent.VK_A){
            leftPressed = false;
        }
        else if(code == KeyEvent.VK_D){
            rightPressed = false;
        }
        else if(code == KeyEvent.VK_S){
            downPressed = false;
        }
        else if(code == KeyEvent.VK_LEFT){
            attackPressed = false;
        }
        else if(code == KeyEvent.VK_RIGHT){
            bombPressed = false;
        }
        else if(code == KeyEvent.VK_UP){
            arrowPressed = false;
        }
        else if(code == KeyEvent.VK_DOWN){
            bummerangPressed = false;
        }
    }

    public boolean anyButtonPressed(){
        return (upPressed || downPressed || rightPressed || leftPressed || attackPressed || bombPressed || arrowPressed || bummerangPressed);
    }

    public boolean anyRunButtonPressed(){
        return (upPressed || downPressed || rightPressed || leftPressed);
    }
    public int numberofactiveButtons(){
        int i = 0;
        if(upPressed)i++;
        if(downPressed)i++;
        if(rightPressed)i++;
        if(leftPressed)i++;
        return i;
    }
    
}
