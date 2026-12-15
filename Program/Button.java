public class Button {
    private int x;
    private int y;

    // both of the below variables are used to store the button's symbol, depending on if it is an int or a string
    private int intSymbol = -1;
    private String stringSymbol = "none";

    private String filename;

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

    public int getIntSymbol() {
        return intSymbol;
    }

    public String getStringSymbol() {
        return stringSymbol;
    }

    public String getFileName() {
        return filename;
    }

    public void draw(int Symbol, String Filename) { // this is used to draw a button that has a int symbol
        intSymbol = Symbol; // updates the button symbol so that it can be added to the displayValues later
        filename = Filename;

        StdDraw.setPenColor(115, 115, 115);

        StdDraw.filledRectangle(x, y, 2.25, 2.25);
        StdDraw.picture(x, y, filename);
    }

    public void draw(String Symbol, String Filename) { // this is used to draw a button that has a string symbol
        stringSymbol = Symbol; // updates the button symbol so that it can be added to the displayValues later
        filename = Filename;

        StdDraw.setPenColor(115, 115, 115);

        StdDraw.filledRectangle(x, y, 2.25, 2.25);
        StdDraw.picture(x, y, filename);
    }

    public void isClicked(String[] displayList, int j, String fileName) {
        if (stringSymbol.equals("none") && intSymbol != -1) {
                displayList[j] = Integer.toString(intSymbol); // updates the displayValues index with the button's symbol if it is an int
                System.out.println(displayList[j]);
                slotOperations.update(j, fileName);
        }
        if (intSymbol == -1 && !(stringSymbol.equals("none"))) {
                displayList[j] = stringSymbol; // updates the displayValues index with the button's symbol if it is an int
                System.out.println(displayList[j]);
                slotOperations.update(j, fileName);
            }
        }
}
