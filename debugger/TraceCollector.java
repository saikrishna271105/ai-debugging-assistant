package debugger;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class TraceCollector {

    private static final List<String> trace = new ArrayList<>();

    public static void log(String msg) {
        trace.add(msg);
    }

    public static void save() {
        try (FileWriter fw =
            new FileWriter(Config.OUTPUT_DIR + "trace.log")) {

            for (String t : trace)
                fw.write(t + "\n");

        } catch (Exception ignored) {}
    }
}
