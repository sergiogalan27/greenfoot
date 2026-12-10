import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends Actor
{
    private int turnSpeed = 4;
    private int moveSpeed = 2;
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        // Add your action code here.
        //When the player press the mouse button
        //the character should turn towards the mouse
        if(Greenfoot.mouseClicked(null)){
            turn(turnSpeed);
            int mouseX = Greenfoot.getMouseInfo().getX();
            int mouseY = Greenfoot.getMouseInfo().getY();
            turnTowards(mouseX,mouseY);
            move(moveSpeed);
        }
        
        if(Greenfoot.isKeyDown("left")){
        turn(-turnSpeed);
    }
       if(Greenfoot.isKeyDown("right")){
        turn(turnSpeed);
    }
       if(Greenfoot.isKeyDown("up")){
        move(moveSpeed);
    }
       if(Greenfoot.isKeyDown("down")){
        move(-moveSpeed);
    }
    }
}

