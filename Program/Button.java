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

    public void draw(int Symbol, String filename) { // this is used to draw a button that has a int symbol
        int intSymbol = Symbol; // updates the button symbol so that it can be added to the displayValues later

        StdDraw.setPenColor(115, 115, 115);

        StdDraw.filledRectangle(x, y, 1.5, 1.5);
        StdDraw.picture(x, y, filename);
    }

    public void draw(String Symbol, String filename) { // this is used to draw a button that has a string symbol
        String stringSymbol = Symbol; // updates the button symbol so that it can be added to the displayValues later

        StdDraw.setPenColor(115, 115, 115);

        StdDraw.filledRectangle(x, y, 1.5, 1.5);
        StdDraw.picture(x, y, filename);
    }

    public void isClicked(String[] displayList, int j) {
        if (stringSymbol.equals("none") && intSymbol != 1) {
            displayList[j] = Integer.toString(intSymbol); // updates the displayValues index with the button's symbol if it is an int
            System.out.println(displayList[j]);
        }
        if (intSymbol == -1 && !(stringSymbol.equals("none"))) {
            displayList[j] = stringSymbol; // updates the displayValues index with the button's symbol if it is a string
            System.out.println(displayList[j]);
        }
    }
}
