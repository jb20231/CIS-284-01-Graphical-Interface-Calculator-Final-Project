import StdDraw.java;

public class graphicSetup {
    // width and height for scale
    private final int width = 12;
    private final int height = 24;

    // the following int arrays function as storage for x and y coordinates for points. Easy to refer back to in calculatorProgram.
    

    private void setBackground() {
        // the following code draws the background and sets scale to work within the program
        StdDraw.setCanvasSize(width, height);
        StdDraw.setXscale(0.0, width);
        StdDraw.setYscale(0.0, height);

        // draws the background rectangle
        StdDraw.setPenColor(0, 0, 255);
        StdDraw.filledRectangle(6, 12, 6, 10);
    }

    public void drawBody() {
        // The following code draws the calculator body
        StdDraw.setPenColor(100, 100, 100);
        StdDraw.filledRectangle(6, 12, 5, 7);

        // The following code draws the calculator display 
        StdDraw.setPenColor(0, 0, 0);
        StdDraw.filledRectangle(6, 9, 1, 6);
    }

    public void drawDisplay() {
        StdDraw.setPenColor(75, 75, 75);
        StdDraw.filledRectangle(12, 2, 8, 2);
    }

    public void placeButtons() {
        for (int i = 1; i < 11; i++) { // i is used as y for placing buttons
        for (int a = 1; a < 4; a++) { // a is used as x for placing buttons
            button Button = new button(a, i, );
            button.setX(a);
            button.setY(i);
            calcButton.setSymbol(Integer.toString(numSymbol));
            buttons[index] = calcButton;
            numSymbol++;
        }
    }
    }
}
