package FileWriter;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExample {
    public static void main(String[] args) {
        String path = "src/FileWriter/temp.txt";

        try (FileWriter fw = new FileWriter(path)) {
            // write(int c) - writes a single character
            fw.write('A'); // writes 'A'
            fw.write('\n');

            // write(char[] cbuf) - writes entire char array
            char[] buffer = "Hello from char array\n".toCharArray();
            fw.write(buffer);

            // write(char[] cbuf, int off, int len) - write a slice of a char array
            char[] sliceSource = "0123456789ABCDEFGHIJ\n".toCharArray();
            fw.write(sliceSource, 10, 11); // writes "ABCDEFGHIJ\n"

            // write(String str) - write whole string
            fw.write("This is a whole string.\n");

            // write(String str, int off, int len) - write substring
            String s = "SubstringExample\n";
            fw.write(s, 0, 9); // writes "Substring"

            fw.write('\n');

            // append(CharSequence csq) - append a CharSequence
            fw.append("Appended via CharSequence\n");

            // append(CharSequence csq, int start, int end) - append subsequence
            fw.append("AppendRangeExample", 6, 11); // appends "Range"

            fw.append('\n');

            // append(char c) - append single character
            fw.append('Z');
            fw.append('\n');

            // flush to ensure data is written out
            fw.flush();

            System.out.println("File written successfully to `" + path + "`.");
        } catch (IOException e) {
            System.err.println("An error occurred while writing the file: " + e.getMessage());
            e.printStackTrace(System.err);
        }
    }
}
