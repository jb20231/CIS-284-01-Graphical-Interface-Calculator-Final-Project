import java.io.File;
import java.io.FileNotFoundException;

public class calculatorProgram {
  

    public static void main(String[] args) {

        String filenames = "one.png two.png three.png four.png five.png six.png seven.png eight.png nine.png zero.png period.png clear.png plus.png minus.png multiply.png divide.png equals.png delete.png negative.png";
        String[] buttonImages = filenames.split(" "); // holds all the filenames to draw the button images on the panel using .draw

        String[] stringSymbol = {".", "c", "+", "n", "x", "/", "=", "del", "-"};

        Button[] buttons = new Button[19]; // this array stores all of the button objects on the button panel

        String[] displayValues = {"-1", "-1", "-1", "-1", "-1", "-1", "-1", "-1"}; // this variable holds the list of values present in the display which will be used for calcs

        setGraphicsBody.drawBackground();
        setGraphicsBody.drawStaticFeatures(); // these two lines set up the background and basic calculator shape
        
        // * // * // * // * // * // * // * //

        setGraphicsBody.drawNumButtons(buttons, buttonImages); // draws nunmber buttons
    
        // * // * // * // * // * // * // * //

        setGraphicsBody.drawStringButtons(buttons, stringSymbol, buttonImages); // draws remaining buttons

        // * // * // * // * // * // * // * //

        boolean equals = false; // tracks if the equals sign was the last button pressed

        while (true) { // this loop handles active program processes (button presses)
            double x = 0; // resets click coordinates
            double y = 0; // resets click coordinates
            if (StdDraw.isMousePressed()) {
                x = StdDraw.mouseX();
                y = StdDraw.mouseY();

                for (int i = 0; i < buttons.length; i++) { // this for loop loops through the buttons array and finds which button is clicked
                    if (x < buttons[i].getX() + 2.25 && x > buttons[i].getX() - 2.25) { // checks if the mouse x falls in x range of button
                        if (y < buttons[i].getY() + 2.25 && y > buttons[i].getY() - 2.25) { // checks if the mouse y falls in y range of button
                        for (int j = 0; j < displayValues.length; j++) { // this nested for loop finds the next available slot and passes that slot to the insance method
                            if (buttons[i].getStringSymbol() == "c") { // clear slots
                                slotOperations.clearSlots(displayValues);
                                StdDraw.pause(10);
                                equals = false;
                                break;
                            }
                            if (buttons[i].getStringSymbol() == "del" && equals == false) {
                                for (int v = 0; v < displayValues.length; v++) { 
                                    if (v == displayValues.length - 1) {
                                        slotOperations.deleteSlot(displayValues, v);
                                    }
                                    else if (displayValues[v + 1].equals("-1")) {
                                        slotOperations.deleteSlot(displayValues, v);
                                    }
                                }
                                StdDraw.pause(10);
                                break;
                            }
                            if (buttons[i].getStringSymbol() == "=" && equals == false) {
                                boolean perform = true;
                                for (int v = 0; v < displayValues.length; v++) { // checks logic of the operators to see if they are valid
                                    if (v == 0) {
                                        if (displayValues[v].equals("+") || displayValues[v].equals("n") || displayValues[v].equals("x") || displayValues[v].equals("/")) { perform = false; }
                                    }
                                    else if (v == 7) {
                                        if (displayValues[v].equals("+") || displayValues[v].equals("n") || displayValues[v].equals("x") || displayValues[v].equals("/") || displayValues[v].equals("-")) { perform = false; }
                                    }
                                    else if (displayValues[v].equals("+") || displayValues[v].equals("n") || displayValues[v].equals("x") || displayValues[v].equals("/")) {
                                        if (displayValues[v - 1].equals("+") || displayValues[v - 1].equals("n") || displayValues[v - 1].equals("x") || displayValues[v - 1].equals("/")) { perform = false; }
                                    }
                                    else if (v != 7) {
                                        if (displayValues[v + 1].equals("+") || displayValues[v + 1].equals("n") || displayValues[v + 1].equals("x") || displayValues[v + 1].equals("/") || displayValues[v + 1].equals("-") || displayValues[v + 1].equals(".")) { perform = false;}
                                    }
                                    else if (displayValues[v].equals("-")) {
                                        if (displayValues[v - 1].equals("-")) { perform = false; }
                                    }
                                    }
                                if (perform == true) { // if perform is false from above checks, the program will not evaluate the improper input
                                    slotOperations.concat(displayValues, buttonImages);
                                    equals = true;
                                }
                                StdDraw.pause(10);
                                break;
                                
                            }
                            if (displayValues[j].equals("-1") && !(buttons[i].getStringSymbol().equals("del")) && !(buttons[i].getStringSymbol().equals("c")) && !(buttons[i].getStringSymbol().equals("=")) && equals == false) {
                                buttons[i].isClicked(displayValues, j, buttons[i].getFileName()); // j is the index in the displayValues which will be updated
                                StdDraw.pause(10);
                                break;
                            }
                            }
                        }
                    }
                }

                while (StdDraw.isMousePressed()) {
                    StdDraw.pause(10);
                }
            }
            StdDraw.pause(10);
        }
    }
}
