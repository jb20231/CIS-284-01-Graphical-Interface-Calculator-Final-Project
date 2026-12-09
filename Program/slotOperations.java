public class slotOperations {
    public static void drawSlots() {
        
    }

    public static void update(String[] displayValues, int j, String filename, Button button) {
        int leftBorder = 12; // bounds of the display rectangle are 12 on the left and 36 on the right.
        int y = 41; // this is the center y of the display rectangle
        if (j == 0) { StdDraw.picture(leftBorder, y, filename); }
        else if (j != 0) { StdDraw.picture(leftBorder + 4 * j, y, filename); }
    }

    public static void clearSlots(String[] displayValues) {
        for (int i = 0; i < displayValues.length; i++) {
            displayValues[i] = "-1";
        }
        StdDraw.filledRectangle(25, 41, 12, 3);
    }

    public static void deleteSlot(String[] displayValues, int j) {
        displayValues[j] = "-1";
        StdDraw.filledRectangle(12 + 4 * j, 41, 2, 2);
    }

    public static void evaluate(String[] displayValues) {
        for (int i = 0; i < displayValues.length; i++) {
            
        }
        for (int i = 0; i < displayValues.length; i++) { // this loop resets all of the display values
            displayValues[i] = "-1";
        }
        StdDraw.filledRectangle(12, 41, 2, 2);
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
