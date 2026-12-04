import java.util.ArrayList;

public class calculatorProgram {
    private button[] buttons = new button[20]; // tracks button locations and symbols for clicking
    private int numSymbol = 0;
    private int index = 0;
    
    private void setGraphics() {
       
    }

    private void isClicked() {
    for (int i = 0; i < buttons.length; i++) {
        if (click > buttons[i].getX() - buttonWidth && click < buttons[i].getX() + buttonWidth) {
            if (click > buttons[i].getY() - buttonHeight && click < buttons[i].getY() + buttonHeight) {
                for (i = 0; i < slotObjects.length; i++) {
                    if (slotObjects[i].getIntValue() == -1 && slotObjects[i].getStringValue().equals("none")) {
                        continue;
                    else if (slotObjects[i].getIntValue() != -1 || !slotObjects[i].getStringValue().equals("none")) {
                        slotObjects[i].setValue = button.getSymbol();
                    }
                    }
                }
            }
        }
    }
}

    public static void main(String[] args) {
        setBackground();
        drawBody();
        drawDisplay();
        placeButtons();

        setGrapihcs();
    }
}


