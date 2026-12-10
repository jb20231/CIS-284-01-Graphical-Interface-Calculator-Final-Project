import java.awt.Color;

public class setGraphicsBody {
    int panelWidth = 32; // used to draw buttons, dividing the width by the number of buttons per row (4)
    int panelHeight = 38; // this is used to draw buttons, dividing the button panel height by the number of buttons per column (5)
    
    public static void drawBackground() {
        StdDraw.setCanvasSize(800, 800); // sets dimensions to refer to when drawing features and buttons
        StdDraw.setXscale(0, 50);
        StdDraw.setYscale(0, 50);
        StdDraw.clear(Color.blue);
    }

    public static void drawStaticFeatures() {
        StdDraw.setPenColor(155, 155, 155);
        StdDraw.filledRectangle(25, 25, 17.5, 22); // draws the calculator body

        StdDraw.setPenColor(100, 100, 100);
        StdDraw.filledRectangle(25, 41, 17, 3); // draws the display window
    }

    public static void drawNumButtons(Button[] buttons, String[] buttonImages) {
        int intSymbol = 1; // tracks what int the button will be assigned as its symbol
        int column = 12; // used to iterate through columns to place the buttons
        int row = 28; // used to iterate through rows to place the button

        for (int i = 0; i < 10; i++) { // this loop draws number buttons
            if (row == 7) { column = 20; } // checks to see if the button being drawn is 0
            buttons[i] = new Button(column, row);
            buttons[i].draw(intSymbol, buttonImages[i]); // draws button and sets its s
            column += 8;
            
            if (column == 36) { column = 12; row -= 7; }
            if (row == 0 && column == 20) { break; }
            if (intSymbol != 10) { intSymbol++; } if (intSymbol == 10) { intSymbol = 0;} // sets 10th button to 0

        }
    }

    public static void drawStringButtons(Button[] buttons, String[] stringSymbol, String[] buttonImages) {
        int index = 0;
        int column = 12; // used to iterate through columns to place the buttons
        int row = 28; // used to iterate through rows to place the button

        for (int i = 10; i < 18; i++) { // sets the remainder of the buttons
            if (i == 10) { column = 12; row = 7; } // sets position to place the period button
            if (i == 11) { column = 28; row = 7; } // sets position to place the delete button
            if (i == 17) { column = 28; row = 35; } // sets coordinates for placing the last button, the delete
            buttons[i] = new Button(column, row);
            buttons[i].draw(stringSymbol[index], buttonImages[i]); // draws button and sets its symbol
            row -= 7;
            index++;
            if (i == 11) { column = 36; row = 35; }
        }
    }
}