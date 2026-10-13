/**
 * This class represents a simple picture. You can draw the picture using
 * the draw method. But wait, there's more: being an electronic picture, it
 * can be changed. You can set it to black-and-white display and back to
 * colors (only after it's been drawn, of course).
 *
 * This class was written as an early example for teaching Java with BlueJ.
 * 
 * @author  Michael Kolling and David J. Barnes
 * @version 2011.07.31
 */
public class Picture
{
    private Square wall;
    private Square window;
    private Triangle roof;
    private Circle sun;
    private Circle moon;
    private Square grass;
    private Person persona1;
    private Person persona2;
    /**
     * Constructor for objects of class Picture
     */
    public Picture()
    {
        // nothing to do... instance variables are automatically set to null
    }

    /**
     * Draw this picture.
     */
    public void draw()
    {
        wall = new Square();
        wall.moveHorizontal(-140);
        wall.moveVertical(20);
        wall.changeSize(120);
        wall.makeVisible();
        
        window = new Square();
        window.changeColor("black");
        window.moveHorizontal(-120);
        window.moveVertical(40);
        window.changeSize(40);
        window.makeVisible();

        roof = new Triangle();  
        roof.changeSize(60, 180);
        roof.moveHorizontal(20);
        roof.moveVertical(-60);
        roof.makeVisible();

        sun = new Circle();
        sun.changeColor("yellow");
        sun.moveHorizontal(100);
        sun.moveVertical(-40);
        sun.changeSize(80);
        sun.makeVisible();
        
        
        moon = new Circle();
        moon.makeInvisible();
        moon.changeSize(30);
        moon.moveHorizontal(-120);
        moon.changeColor("magenta");
        
        
        grass = new Square();
        grass.changeSize(500);
        grass.moveVertical(140);
        grass.changeColor("green");
        grass.moveHorizontal(-310);
        grass.makeVisible();
        
        
        persona1 = new Person();
        persona1.moveHorizontal(-300);
        persona1.moveVertical(35);
        persona1.makeVisible();
        
        
        persona2 = new Person();
        persona2.moveHorizontal(250);
        persona2.moveVertical(35);
        persona2.makeVisible();
        
        
        
        sun.slowMoveVertical(250);
        moon.makeVisible();
    }

    /**
     * Change this picture to black/white display
     */
    public void setBlackAndWhite()
    {
        if (wall != null)   // only if it's painted already...
        {
            wall.changeColor("black");
            window.changeColor("white");
            roof.changeColor("black");
            sun.changeColor("black");
        }
    }

    /**
     * Change this picture to use color display
     */
    public void setColor()
    {
        if (wall != null)   // only if it's painted already...
        {
            wall.changeColor("red");
            window.changeColor("black");
            roof.changeColor("green");
            sun.changeColor("yellow");
        }
    }

     public void amanecer()
    {
        if (wall != null)   // only if it's painted already...
        {
            moon.makeInvisible();
            sun.slowMoveVertical(-250);
            persona1.slowMoveHorizontal(150);
            persona2.slowMoveHorizontal(-180);
        }
    }
}
