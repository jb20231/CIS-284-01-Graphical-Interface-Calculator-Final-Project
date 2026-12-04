import java.awt.Color;

class setGraphicsBody {
    public static void drawBackground() {
        StdDraw.setCanvasSize(800, 800); // sets dimensions to refer to when drawing features and buttons
        StdDraw.setXscale(0, 50);
        StdDraw.setYscale(0, 50);
        StdDraw.clear(Color.blue);
    }

    public static void drawStaticFeatures() {
        StdDraw.setPenColor(155, 155, 155);
        StdDraw.filledRectangle(25, 25, 15, 22); // draws the calculator body

        StdDraw.setPenColor(100, 100, 100);
        StdDraw.filledRectangle(25, 41, 12, 3); // draws the display window
    }

}