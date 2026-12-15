import java.io.File;
import java.io.FileNotFoundException;
public class slotOperations {

    public static void update(int j, String filename) {
        int leftBorder = 10; // bounds of the display rectangle are 12 on the left and 36 on the right.
        int y = 41; // this is the center y of the display rectangle
        if (filename.equals(".")) { y = 39; } // will place a decimal point lower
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

        if (j == 0) {StdDraw.filledRectangle(10.5, 41, 2.5, 3); }
        if (!(j == 0)) { StdDraw.filledRectangle(10 + 4 * j, 41, 2.5, 3); }
    }

    public static void concat(String[] displayValues, String[] buttonImages) { // turns displayValues into a string to be evaluated by the evaluate method
        String values = "";
        for (int i = 0; i < displayValues.length; i++) {
            if (!displayValues[i].equals("-1")) {
                 values += displayValues[i];
            }
        }
        double display = evaluate(values, buttonImages);
        setGraphicsBody.equalsSet(display, buttonImages);
    }

    static double returnError = 0.0;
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
        if (!(values.indexOf("n") == -1)) { 
            split = values.split("n", 2);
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
            double returnValues = Double.parseDouble(values);
            return returnValues;
        }

        int returnValues = Integer.parseInt(values);
        return returnValues;
    }
}