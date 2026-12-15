import java.awt.Color;
import java.io.File;
import java.io.FileNotFoundException;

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

        for (int i = 10; i < 19; i++) { // sets the remainder of the buttons
            if (i == 10) { column = 12; row = 7; } // sets position to place the period button
            if (i == 11) { column = 28; row = 7; } // sets position to place the delete button
            if (i == 17) { column = 28; row = 35; } // sets coordinates for placing the last button, the delete
            if (i == 18) { column = 20; row = 35; buttons[i] = new Button(column, row); buttons[i].draw(stringSymbol[8], buttonImages[18]); return; }
            buttons[i] = new Button(column, row);
            buttons[i].draw(stringSymbol[index], buttonImages[i]); // draws button and sets its symbol
            row -= 7;
            index++;
            if (i == 11) { column = 36; row = 35; }
        }
    }

    public static void equalsSet(double value, String[] buttonImages) { // updates the displayValues and numbers on screen after evaluating
        String valueString = Double.toString(value);
        String filename = "";
        char character;
        StdDraw.filledRectangle(25, 41, 17, 3); // clears previous display from view

        for (int i = 0; i < valueString.length(); i++) {
            character = valueString.charAt(i);
            if (character == '0') {
                filename = buttonImages[9];
            }
            if (character == '1') {
                filename = buttonImages[0];
            }
            if (character == '2') {
                filename = buttonImages[1];
            }
            if (character == '3') {
                filename = buttonImages[2];
            }
            if (character == '4') {
                filename = buttonImages[3];
            }
            if (character == '5') {
                filename = buttonImages[4];
            }
            if (character == '6') {
                filename = buttonImages[5];
            }
            if (character == '7') {
                filename = buttonImages[6];
            }
            if (character == '8') {
                filename = buttonImages[7];
            }
            if (character == '9') {
                filename = buttonImages[8];
            }
            if (character == '.') {
                filename = buttonImages[10];
            }
            if (character == '-') {
                filename = buttonImages[13];
            }
            int y = 41;
            if (character == '.') { y = 39; }
            if (i == 0) { StdDraw.picture(10, y, filename); }
            if (i != 0) { StdDraw.picture(10 + 4 * i, y, filename); }
            if (i == 7) { break; }
        }
    }
}