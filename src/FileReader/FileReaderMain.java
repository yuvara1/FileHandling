// java
package FileReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileReaderMain {
    public static void main(String[] args) {
        if (args != null && args.length > 0) {
            String a = args[0];
            if ("-h".equals(a) || "--help".equals(a)) {
                System.out.println("Usage: java " + FileReaderMain.class.getName() + " [path]");
                System.out.println("If no path is provided, defaults to `src/temp.txt`.");
                return;
            }
        }

        String path = (args != null && args.length > 0) ? args[0] : "src/temp.txt";
        System.out.println("Reading file: " + path);

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            int lineNo = 1;
            while ((line = reader.readLine()) != null) {
                System.out.printf("%4d: %s%n", lineNo++, line);
            }
            System.out.println("File read successfully.");
        } catch (FileNotFoundException e) {
            System.err.println("File not found: `" + path + "`");
            e.printStackTrace(System.err);
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Error reading file `" + path + "`: " + e.getMessage());
            e.printStackTrace(System.err);
            System.exit(1);
        }
    }
}
