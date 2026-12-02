public class slotObject {
    // x and y values will be used to place numbers and strings in the slot, scaled to size.
    private int x;
    private int y;

    private int intValue;
    private String stringValue;

    public void slot(int setX, int setY) { // for int values
        x = setX;
        y = setY;
    }

    public void slot(int setX, int setY, String setValue) { // for strings (+, -, x, /, ., radical, exponent.) -- nil is no set value
        x = setX;
        y = setY;
        stringValue = setValue;
    }

    public void setValue(int val, String value) {
        if (val == -1 && !(value.equals("none"))) { // checks if the value being set is a string value
            stringValue = value;
            intValue = -1;
        }
        else if (value.equals("none") && val != -1) { // checks if the value being set is an int value
            intValue = val;
            stringValue = "none";
        }
        else {
            intValue = -1;
            stringValue = "none";
        }
    }

    public int getIntValue() {
        return intValue;
    }

    public String getStringValue() {
        return stringValue;
    }
}
