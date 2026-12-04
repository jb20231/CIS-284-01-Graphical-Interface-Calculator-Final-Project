public class button {
    private int x;
    private int y;
    private String symbol;

    private void button(int setX, int setY, String setSymbol) {
        x = setX;
        y = setY;
        symbol = setSymbol;
    }

    private int getX() {
        return x;
    }
    private int getY() {
        return y;
    }
    private String getSymbol() {
        return symbol;
    }

    private void draw(String symbolImage) {
        StdDraw.picture(x, y, symbolImage);

    }
}
