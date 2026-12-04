public class Button {
    private int x;
    private int y;

    // both of the below variables are used to store the button's symbol, depending on if it is an int or a string
    int intSymbol = -1;
    String stringSymbol = "none";

    public Button(int bX, int bY) {
        x = bX;
        y = bY;
    }
    
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void draw(int xLocation, int yLocation, int Symbol, String filename) { // this is used to draw a button that has a int symbol
        StdDraw.setPenColor(115, 115, 115);
        StdDraw.filledRectangle(xLocation, yLocation, 1, 1);

        StdDraw.picture(xLocation, yLocation, filename);
    }

    public void draw(int xLocation, int yLocation, String Symbol, String filename) { // this is used to draw a button that has a string symbol
        StdDraw.setPenColor(115, 115, 115);
        StdDraw.filledRectangle(xLocation, yLocation, 1, 1);

        StdDraw.picture(xLocation, yLocation, filename);
    }

    public void isClicked(String[] list, int j) {
        if (stringSymbol.equals("none")) {
            list[j] = Integer.toString(intSymbol); // updates the displayValues index with the button's symbol if it is an int
        }
        if (intSymbol == -1) {
            list[j] = stringSymbol; // updates the displayValues index with the button's symbol if it is a string
        }
    }
}
