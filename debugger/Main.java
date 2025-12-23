package debugger;

import analyzer.*;
import explainer.*;

import java.io.FileWriter;

public class Main {

    public static void main(String[] args) throws Exception {

        // USER PROVIDES FILE NAME
        String userFile = "SampleBug.java";

        String error =
            CodeExecutor.execute(userFile);

        if (!error.isEmpty()) {

            try (FileWriter fw =
                new FileWriter("outputs/error.log")) {
                fw.write(error);
            }

            FailureData data =
                FailureData.load();

            String path =
                FailurePathBuilder.build(data);

            String rootCause =
                RootCauseAnalyzer.analyze(data.error);

            String explanation =
                RuleExplainer.explain(rootCause);

            try (FileWriter fw =
                new FileWriter("outputs/report.txt")) {

                fw.write("FAILURE PATH:\n");
                fw.write(path);
                fw.write("\nWHY IT FAILED:\n");
                fw.write(explanation);
            }
        }
    }
}
