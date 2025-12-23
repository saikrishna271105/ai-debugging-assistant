package analyzer;

public class RootCauseAnalyzer {

    public static String analyze(String error) {

        if (error.contains("ArithmeticException"))
            return "Division by zero without validation.";

        if (error.contains("NullPointerException"))
            return "Object reference was null before usage.";

        if (error.contains("IndexOutOfBounds"))
            return "Array or list index exceeded bounds.";

        return "Unhandled runtime exception.";
    }
}
