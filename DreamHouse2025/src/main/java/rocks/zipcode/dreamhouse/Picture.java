package rocks.zipcode.dreamhouse;

import javax.swing.JLayeredPane;

/**
 * This class represents a simple picture. You can draw the picture using
 * the draw method. But wait, there's more: being an electronic picture, it
 * can be changed. You can set it to black-and-white display and back to
 * colors (only after it's been drawn, of course).
 *
 * This class was written as an early example for teaching Java with BlueJ.
 * 
 * @author  Michael Kölling and David J. Barnes
 * @version 1.1  (24 May 2001)
 */
public class Picture
{
    private Square wall;
    private Square window;
    private Triangle roof;
    private Circle sun;
    private MyRectangle pillar;
    private Oval myOval;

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

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(200, 400);
        myOval.moveHorizontal(750);
        myOval.moveVertical(400);
        myOval.changeColor("brown");

        pillar = new MyRectangle();
        pillar.changeColor("cyan");
        pillar.changeSize(500, 100);
        pillar.makeVisible();
        pillar.moveHorizontal(700);
        pillar.moveVertical(400);

        pillar = new MyRectangle();
        pillar.changeColor("brown");
        pillar.changeSize(20, 200);
        pillar.moveHorizontal(900);
        pillar.moveVertical(400);
        pillar.makeVisible();

        roof = new Triangle();
        roof.changeSize(200, 300);
        roof.changeColor("white");
        roof.moveHorizontal(920);
        roof.moveVertical(300);
        roof.makeVisible();

        wall = new Square();
        wall.changeColor("blue");
        wall.moveVertical(550);
        wall.moveHorizontal(-100);
        wall.changeSize(1400);
        wall.makeVisible();

        moveLeftPlanter(0 , 0);

        moveRightPlanter(0, 0);

        sun = new Circle();
        sun.changeColor("green");
        sun.moveHorizontal(5);
        sun.moveVertical(500);
        sun.changeSize(750);
        sun.makeVisible();

        window = new Square();
        window.changeColor("black");
        window.moveHorizontal(190);
        window.moveVertical(350);
        window.changeSize(300);
        window.makeVisible();

        window = new Square();
        window.changeColor("black");
        window.moveHorizontal(400);
        window.moveVertical(450);
        window.changeSize(200);
        window.makeVisible();

        window = new Square();
        window.changeColor("black");
        window.moveHorizontal(70);
        window.moveVertical(450);
        window.changeSize(200);
        window.makeVisible();

        pillar = new MyRectangle();
        pillar.changeColor("brown");
        pillar.changeSize(90, 150);
        pillar.moveHorizontal(290);
        pillar.moveVertical(500);
        pillar.makeVisible();

        sun = new Circle();
        sun.changeColor("gray");
        sun.moveHorizontal(340);
        sun.moveVertical(540);
        sun.changeSize(20);
        sun.makeVisible();

        window = new Square();
        window.changeColor("sadsky");
        window.moveHorizontal(130);
        window.moveVertical(500);
        window.changeSize(70);
        window.makeVisible();

        window = new Square();
        window.changeColor("sadsky");
        window.moveHorizontal(470);
        window.moveVertical(500);
        window.changeSize(70);
        window.makeVisible();

        roof = new Triangle();
        roof.changeSize(200, 440);
        roof.changeColor("magenta");
        roof.moveHorizontal(350);
        roof.moveVertical(200);
        roof.makeVisible();

        sun = new Circle();
        sun.changeColor("orange");
        sun.moveHorizontal(900);
        sun.moveVertical(-200);
        sun.changeSize(400);
        sun.makeVisible();

            myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(20);
        myOval.moveVertical(-20);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(130);
        myOval.moveVertical(-5);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(220);
        myOval.moveVertical(-20);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(320);
        myOval.moveVertical(20);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(430);
        myOval.moveVertical(5);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(420);
        myOval.moveVertical(20);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(430);
        myOval.moveVertical(5);
        myOval.changeColor("white");

                myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(700);
        myOval.moveVertical(35);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(750);
        myOval.moveVertical(55);
        myOval.changeColor("white");

        myOval = new Oval();
        myOval.makeVisible();
        myOval.changeSize(100, 200);
        myOval.moveHorizontal(800);
        myOval.moveVertical(35);
        myOval.changeColor("white");

    }

    public void moveRightPlanter(int nudgeH , int nudgeV) {
        
        sun = new Circle();
        sun.changeColor("blue");
        sun.moveHorizontal(540);
        sun.moveVertical(410);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("orange");
        sun.moveHorizontal(558);
        sun.moveVertical(410);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("purple");
        sun.moveHorizontal(574);
        sun.moveVertical(410);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("yellow");
        sun.moveHorizontal(592);
        sun.moveVertical(410);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("pink");
        sun.moveHorizontal(607);
        sun.moveVertical(410);
        sun.changeSize(20);
        sun.makeVisible();

        pillar = new MyRectangle();
        pillar.changeColor("planter");
        pillar.changeSize(90, 30);
        pillar.moveHorizontal(500);
        pillar.moveVertical(430);
        pillar.makeVisible();
    }

    public void moveLeftPlanter(int scootchH , int scootchV) {
        
        sun = new Circle();
        sun.changeColor("pink");
        sun.moveHorizontal(125 + scootchH);
        sun.moveVertical(410 + scootchV);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("yellow");
        sun.moveHorizontal(143 + scootchH);
        sun.moveVertical(410 + scootchV);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("purple");
        sun.moveHorizontal(163 + scootchH);
        sun.moveVertical(410 + scootchV);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("orange");
        sun.moveHorizontal(182 + scootchH);
        sun.moveVertical(410 + scootchV);
        sun.changeSize(20);
        sun.makeVisible();

        sun = new Circle();
        sun.changeColor("blue");
        sun.moveHorizontal(202 + scootchH);
        sun.moveVertical(410 + scootchV);
        sun.changeSize(20);
        sun.makeVisible();

        pillar = new MyRectangle();
        pillar.changeColor("planter");
        pillar.changeSize(100, 30);
        pillar.moveHorizontal(83 + scootchH);
        pillar.moveVertical(430 + scootchV);
        pillar.makeVisible();
    }

    /**
     * Change this picture to black/white display
     */
    public void setBlackAndWhite()
    {
        if(wall != null)   // only if it's painted already...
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
        if(wall != null)   // only if it's painted already...
        {
            wall.changeColor("red");
            window.changeColor("black");
            roof.changeColor("green");
            sun.changeColor("yellow");
        }
    }

}
