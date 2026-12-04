import java.io.File;
import java.io.FileNotFoundException;

public class calculatorProgram {

    public static void main(String[] args) {
        // Variables:

        String filenames = "zero.png one.png two.png three.png four.png five.png six.png seven.png eight.png nine.png period.png plus.png minus.png divide.png subtract.png equals.png clear.png delete.png";
        String[] buttonImages = filenames.split(" "); // holds all the filenames to draw the button images on the panel using .draw

        Button[] buttons = new Button[16]; // this array stores all of the button objects on the button panel

        String[] displayValues = {"-1", "-1", "-1", "-1", "-1", "-1", "-1", "-1"}; // this variable holds the list of values present in the display which will be used for calcs

        int panelWidth = 15; // used to draw buttons, dividing the width by the number of buttons per row (4)
        int panelHeight = 42; // this is used to draw buttons, dividing the button panel height by the number of buttons per column (5)

        // * // * // * // * // * // * // * //

        setGraphicsBody.drawBackground();
        setGraphicsBody.drawStaticFeatures(); // these two lines set up the background and basic calculator shape

        int intSymbol = 0;
        String stringSymbol = ".";

        for (int i = 0; i < buttons.length; i++) {
            if (i < 11) { buttons[i].draw(panelWidth/i, panelHeight/i, intSymbol, buttonImages[i]); }
            if (i >= 11) { buttons[i].draw(panelWidth/i, panelHeight/i, stringSymbol, buttonImages[i]); }
            
        }

        while (true) {
            if (StdDraw.isMousePressed()) {
                double x = StdDraw.mouseX();
                double y = StdDraw.mouseY();

                for (int i = 0; i < buttons.length; i++) { // this for loop loops through the buttons array and finds which button is clicked
                    if (buttons[i].getX() == x && buttons[i].getY() == y) {
                        for (int j = 0; j < displayValues.length; j++) { // this nested for loop finds the next available slot and passes that slot to the insance method
                            buttons[i].isClicked(displayValues, j); // j is the index in the displayValues which will be updated
                        }
                    }
                }
            }
            StdDraw.pause(10);
        }
    }
}
