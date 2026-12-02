public class calculatorButton {
    private int px;
    private int py;
    private String buttonType;

    private void setX(int x) {
        px = x;
    }
    
    private void setY(int y) {
        py = y;
    }

    private void setType(String type) {
        buttonType = type;
    }

    private int numButtonPress(int displayPosition) {
        if (calculatorProgram.displayPosition == 0 && buttonType.equals("button0")) { return 10; // 10 will skip performing any function
        return 10; 
        }
        else { 
        String[] sections = buttonType.split(" ");
        return Integer.parseInt(sections[1]);
        }
    }
}
