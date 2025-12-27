// java
package InputStreamReader;

import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    static void main(String[] args) {
        try (InputStreamReader isr = new InputStreamReader(System.in)) {
            System.out.println("Encoding: " + isr.getEncoding());
            System.out.println("Type some text and press Enter (Ctrl+D / Ctrl+Z to finish):");

            // read single character (returns int, -1 on EOF)
            int first = isr.read();
            if (first == -1) {
                System.out.println("No input received.");
                return;
            }
            System.out.println("First char read: '" + (char) first + "' (int=" + first + ")");

            // read into a buffer
            char[] buffer = new char[64];
            int read = isr.read(buffer); // reads up to buffer.length
            if (read > 0) {
                System.out.println("Read into buffer (" + read + " chars):");
                System.out.print(new String(buffer, 0, read));
            }

            // read into a buffer slice (offset + length)
            char[] slice = new char[32];
            int readSlice = isr.read(slice, 5, 10); // attempt to read up to 10 chars into slice starting at index 5
            if (readSlice > 0) {
                System.out.println("\nRead into slice (offset 5, len " + readSlice + "):");
                System.out.print(new String(slice, 5, readSlice));
            }

            // skip characters
            long skipped = isr.skip(2);
            System.out.println("\nSkipped " + skipped + " char(s).");

            // ready() indicates if reading won't block (may be false for System.in)
            System.out.println("ready(): " + isr.ready());

            // mark/reset support (InputStreamReader often does not support mark on System.in)
            if (isr.markSupported()) {
                isr.mark(100);
                char[] tmp = new char[10];
                int t = isr.read(tmp);
                System.out.println("\nMarked read: " + (t > 0 ? new String(tmp, 0, t) : "none"));
                isr.reset();
                System.out.println("After reset ready(): " + isr.ready());
            } else {
                System.out.println("mark/reset not supported on this stream.");
            }

            System.out.println("\nDemo complete.");
        } catch (IOException e) {
            System.err.println("I/O error: " + e.getMessage());
            e.printStackTrace(System.err);
        }
    }
}
