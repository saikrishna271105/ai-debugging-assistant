package debugger;

import java.io.*;

public class CodeExecutor {

    public static String execute(String fileName) {

        StringBuilder errors = new StringBuilder();

        try {
            String className = fileName.replace(".java", "");

            // Compile
            Process compile = Runtime.getRuntime().exec(
                "javac " + Config.USER_CODE_DIR + fileName
            );
            compile.waitFor();

            // Run
            Process run = Runtime.getRuntime().exec(
                "java -cp " + Config.USER_CODE_DIR + " " + className
            );

            BufferedReader errorReader =
                new BufferedReader(
                    new InputStreamReader(run.getErrorStream())
                );

            String line;
            while ((line = errorReader.readLine()) != null) {
                errors.append(line).append("\n");
            }

            run.waitFor();

        } catch (Exception e) {
            errors.append(e.getMessage());
        }

        return errors.toString();
    }
}
