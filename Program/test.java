public class test {
    public static double evaluate(String values) {
        String left = "";
        String right = "";
        String[] split = {};

        if (!(values.indexOf("+") == -1)) { 
            split = values.split("\\+", 2);
            left = split[0];
            right = split[1];
            return evaluate(left) + evaluate(right);
        }
        if (!(values.indexOf("-") == -1)) { 
            split = values.split("-", 2);
            left = split[0];
            right = split[1];
            evaluate(left);
            evaluate(right);
            return evaluate(left) - evaluate(right);
        }
        if (!(values.indexOf("x") == -1)) {
            split = values.split("x", 2);
            left = split[0];
            right = split[1];
            evaluate(left);
            evaluate(right);
            return evaluate(left) * evaluate(right);
        }
        if (!(values.indexOf("/") == -1)) {
            split = values.split("/", 2);
            left = split[0];
            right = split[1];
            evaluate(left);
            evaluate(right);
            return evaluate(left) / evaluate(right);
        }
        if (!(values.indexOf(".") == -1)) {
            return Double.parseDouble(values);
        }

        return Integer.parseInt(values);
    }

    public static void main(String[] args) {
        String values = "5-4+5";
        System.out.println(evaluate(values));
    }
}
