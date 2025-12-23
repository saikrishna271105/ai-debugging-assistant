package explainer;

public class AIExplainer {

    public static String explain(String trace,
                                 String error,
                                 String rootCause) {

        return """
Execution Path:
""" + trace + """

Error:
""" + error + """

Root Cause:
""" + rootCause + """

Explain why the program failed.
""";
    }
}
