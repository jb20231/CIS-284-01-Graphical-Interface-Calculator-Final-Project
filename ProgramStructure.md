# CIS-284-01-Graphical-Interface-Calculator-Final-Project
// Classes and APIs //

calculatorProgram -- this class is the main class which manages the other classes that contain methods for specific sorts of functions relating to the program. It coordinates what methods run from what classes and utilizes the APIs of those classes.
    

calculatorButtons -- this class stores all of the methods which are buttons that can be pressed on the calculator interface by the user. Each non-number button has a distinctive method, and all of the number buttons functions have been placed into one method.

    private void numberPress(int num) -- contains the capability to index any number to the windowData arary as well as to display it on the graphics window in the next open slot.

    private void decimalPress() -- does similarly as numberPress though with the decimal point.

    private double add() -- performs addition when the location of the addition button is clicked.
    private double subtract() -- performs subtraction when the location of the subtraction button is clicked.
    private double multiply() -- performs multiplication when the location of the multiplication button is clicked.
    private double divide() -- performs division when the locaiton of the division button is clicked.

    private double exponent() -- allows the user to continue entering values after the exponent button is pressed until the enter key is pressed

    private double root() -- allows the user to set up a root and the exponent (from number buttons) which they would like to inverse, letting the user continue once the enter key is pressed.

    private double enter(boolean exponent) -- solves whatever is inputted into the window unless an error is caught if what is inputted is not mathematically solvable and also allows for the functioning of root and exponent.

    private void delete() -- deletes the visibile entry on the preceding slot relative to the one currently being editted.

    private void clear() -- clears visible values from all slots in the graphical output line on the calculator.

graphicSetup -- This class controls the intial setup of the graphical components for the program before the user begins to make inputs to the program using the graphical buttons in the window. It does this by way of drawing the calculator body and background and placing the interactable buttons on the screen that the user can press.

    private void drawBody() -- used to draw the body of the calculator before the program user interacts with the buttons.
    private void placeButtons() -- places the buttons on the calculator in the graphics window at their precise intended locations so that the user can then interact with them.
    
    private void slot1() -- this slot and the others like it essentially function as indexes in an array, although they are easier to work with and easily compatible with showing up in the graphical output line on the calculator.

    private void slot2() -- the next slot to the right of the previous.
    private void slot3() -- the next slot to the right of the previous.
    private void slot4() -- the next slot to the right of the previous.
    private void slot5() -- the next slot to the right of the previous.
    private void slot6() -- the next slot to the right of the previous.
    private void slot7() -- the next slot to the right of the previous.
    private void slot8() -- the next slot to the right of the previous.
    private void slot9() -- the next slot to the right of the previous.

