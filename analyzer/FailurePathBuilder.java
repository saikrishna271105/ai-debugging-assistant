package analyzer;

public class FailurePathBuilder {

    public static String build(FailureData data) {

        StringBuilder sb = new StringBuilder();
        for (String t : data.trace)
            sb.append("→ ").append(t).append("\n");

        return sb.toString();
    }
}
