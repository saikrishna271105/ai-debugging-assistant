package analyzer;

import java.nio.file.*;
import java.util.*;

public class FailureData {

    public List<String> trace;
    public String error;

    public static FailureData load() throws Exception {

        FailureData data = new FailureData();

        Path tracePath = Paths.get("outputs/trace.log");
        Path errorPath = Paths.get("outputs/error.log");

        // If trace file does not exist, use empty trace
        if (Files.exists(tracePath)) {
            data.trace = Files.readAllLines(tracePath);
        } else {
            data.trace = new ArrayList<>();
        }

        // Error file MUST exist for failure analysis
        if (Files.exists(errorPath)) {
            data.error = Files.readString(errorPath);
        } else {
            data.error = "No runtime error captured.";
        }

        return data;
    }
}
