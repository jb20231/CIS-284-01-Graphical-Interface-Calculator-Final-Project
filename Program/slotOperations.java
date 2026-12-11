import java.io.File;
import java.io.FileNotFoundException;
public class slotOperations {
    public static void drawSlots() {
        
    }

    public static void update(int j, String filename) {
        int leftBorder = 10; // bounds of the display rectangle are 12 on the left and 36 on the right.
        int y = 41; // this is the center y of the display rectangle
        if (filename.equals(".")) { y -= 1.5; } // will place a decimal point lower
        if (j == 0) { StdDraw.picture(leftBorder, y, filename); }
        else if (j != 0) { StdDraw.picture(leftBorder + 4 * j, y, filename); }
    }

    public static void clearSlots(String[] displayValues) {
        for (int i = 0; i < displayValues.length; i++) {
            displayValues[i] = "-1";
        }
        StdDraw.setPenColor(100, 100, 100);
        StdDraw.filledRectangle(25, 41, 17, 3);
    }

    public static void deleteSlot(String[] displayValues, int j) { // resets slot value to default and takes number off of display
        displayValues[j] = "-1";
        StdDraw.setPenColor(100, 100, 100);
        StdDraw.filledRectangle(10 + 2 * j, 41, 3, 3);
    }

    public static void concat(String[] displayValues, String[] buttonImages) { // turns displayValues into a string to be evaluated by the evaluate method
        String values = "";
        for (int i = 0; i < displayValues.length; i++) {
            values += displayValues[i];
        }
        evaluate(values, buttonImages);
    }

    public static double evaluate(String values, String[] buttonImages) { // for using = button, evaluates values string using recursion and order of ops
        String left = "";
        String right = "";
        String[] split = {};

        if (!(values.indexOf("+") == -1)) { 
            split = values.split("\\+", 2);
            left = split[0];
            right = split[1];
            return evaluate(left, buttonImages) + evaluate(right, buttonImages);
        }
        if (!(values.indexOf("-") == -1)) { 
            split = values.split("-", 2);
            left = split[0];
            right = split[1];
            evaluate(left, buttonImages);
            evaluate(right, buttonImages);
            return evaluate(left, buttonImages) - evaluate(right, buttonImages);
        }
        if (!(values.indexOf("x") == -1)) {
            split = values.split("x", 2);
            left = split[0];
            right = split[1];
            evaluate(left, buttonImages);
            evaluate(right, buttonImages);
            return evaluate(left, buttonImages) * evaluate(right, buttonImages);
        }
        if (!(values.indexOf("/") == -1)) {
            split = values.split("/", 2);
            left = split[0];
            right = split[1];
            evaluate(left, buttonImages);
            evaluate(right, buttonImages);
            return evaluate(left, buttonImages) / evaluate(right, buttonImages);
        }
        if (!(values.indexOf(".") == -1)) {
            StdDraw.filledRectangle(12, 41, 2, 2);
            double returnValues = Double.parseDouble(values);
            setGraphicsBody.equalsSet(returnValues, buttonImages);
            return returnValues;
        }

        int returnValues = Integer.parseInt(values);
        setGraphicsBody.equalsSet(returnValues, buttonImages);
        return returnValues;
    }
      

    public static boolean slotsFull(String[] displayValues) {
        int markedVals = 0; // tracks how many values are full
        for (int i = 0; i < displayValues.length; i++) {
            if (!(displayValues[i].equals("-1"))) {
                markedVals +=1;
            }
        }
        
        if (markedVals == displayValues.length) { return true; }
        else { return false; }
    }

    public static void del(String[] displayValues) {

    }

    public static void clear(String[] displayValues) {

    }
}
