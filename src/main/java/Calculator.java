public class Calculator {

    public double findResult(String option, String first, String second) {
        int a = parse(first);
        int b = parse(second);

        return switch (option) {
            case "add" -> add(a, b);
            case "subtract" -> subtract(a, b);
            case "multiply" -> multiply(a, b);
            case "divide" -> divide(a, b);
            default -> throw new IllegalArgumentException("unknown operation: " + option);
        };
    }

    private int add(int first, int second) {
        return first + second;
    }

    private int subtract(int first, int second) {
        return first - second;
    }

    private int multiply(int first, int second) {
        return first * second;
    }

    private double divide(int first, int second) {
        return (double) first / second;
    }

    private int parse(String string) {
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            System.out.println("Incorrect input");
            return 0;
        }
    }
}
