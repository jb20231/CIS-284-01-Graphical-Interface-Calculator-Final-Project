import java.util.ArrayList;

public class calculatorProgram {
    private button[] buttons = new button[20]; // tracks button locations and symbols for clicking
    private int numSymbol = 0;
    private int index = 0;
    
    graphicSetup.setBackground();
    graphicSetup.drawBody();
    graphicSetup.drawDisplay();
    graphicSetup.placeButtons();

    for (int i = 0; i < buttons.length; i++) {
        if (click > buttons[i].getX() - buttonWidth && click < buttons[i].getX() + buttonWidth) {
            if (click > buttons[i].getY() - buttonHeight && click < buttons[i].getY() + buttonHeight) {
                System.out.println(buttons[i].getSymbol());
            }
        }
    }
}

