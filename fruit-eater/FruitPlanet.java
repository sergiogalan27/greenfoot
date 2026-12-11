import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * In my world, there will be an adventurer, who has arrived on a new planet
 * on which infinite fruits fall from the sky, and also ...
 *
 * @author Sergio
 * @version alfa 1
 */
public class FruitPlanet extends World
{

    /**
     * Constructor for objects of class MyWorld.
     *
     */
    public FruitPlanet()
    {
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1);

        //create an instance of class Player
        Player babyAdventurer = new Player();

        //Add the player object to our world
        addObject(babyAdventurer, getWidth()/ 2, getHeight() / 2);
        

        //Creo una fila de abejas separadas la misma distancia

        int initY = 50;
        crearFilaAbejas(2, initY);
        initY = initY + 50;
        crearFilaAbejas(2, initY);
        initY = initY + 50;
        crearFilaAbejas(2, initY);
        initY = initY + 50;
        showText("value of y" + initY, 100, 100);
        
        for(int i = 0; i < 4; i++){
        crearFilaAbejas(2, initY);
        initY = initY + 50;
        }
        createFood();

    }
    private void createFood(){
        int randomX =Greenfoot.getRandomNumber(getWidth());
        addObject(new Bread(), randomX, 10);
    }

    /**
     * Crea una fila de abejas separadas la misma distancia.
     * @param numObjetos cuántas abejas hay en la fila
     * @param y altura (coordenada y) de la fila
     */

    public void crearFilaAbejas(int numObjetos, int y)
    {
        int separacion = getWidth() / (numObjetos + 1);

        for (int i = 1; i <= numObjetos; i++)
        {
            addObject(new Bee(), separacion * i, y);
        }
    }
}

