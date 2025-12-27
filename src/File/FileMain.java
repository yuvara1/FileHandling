package File;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileMain {
    private static void printFileInfo(File file) {
        if (file == null) {
            System.out.println("No file provided.");
            return;
        }

        System.out.println("File exists: " + file.exists());
        System.out.println("File path: " + file.getAbsolutePath());
        System.out.println("File name: " + file.getName());
        System.out.println("File writable: " + file.canWrite());
        System.out.println("File readable: " + file.canRead());
        System.out.println("File size in bytes: " + file.length());
        System.out.println("File last modified: " + file.lastModified());
        System.out.println("File is directory: " + file.isDirectory());
        System.out.println("File is file: " + file.isFile());
        System.out.println("File is hidden: " + file.isHidden());

        if (!file.exists()) {
            System.out.println("File does not exist. Skipping content read.");
            return;
        }

        if (file.isDirectory()) {
            System.out.println("Path is a directory. Skipping content read.");
            return;
        }

        // read this file data
        readFile(file);
    }

    private static File createFile(String path) {
        if (path == null || path.isBlank()) {
            System.out.println("Invalid path.");
            return null;
        }

        File file = new File(path);
        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                if (parent.mkdirs()) {
                    System.out.println("Created parent directories: " + parent.getAbsolutePath());
                } else {
                    System.out.println("Failed to create parent directories: " + parent.getAbsolutePath());
                }
            }

            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
                printFileInfo(file);
            } else {
                System.out.println("File already exists: " + file.getAbsolutePath());
            }
            return file;
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
            return null;
        }
    }

    private static void updateFile(File file, String content) {
        if (file == null) {
            System.out.println("No file provided to update.");
            return;
        }
        if (content == null) {
            System.out.println("No content provided to append.");
            return;
        }

        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                if (!parent.mkdirs()) {
                    System.out.println("Failed to create parent directories: " + parent.getAbsolutePath());
                }
            }

            try (FileWriter fw = new FileWriter(file, true)) { // append mode
                fw.write(content);
            }
            System.out.println("Successfully appended to the file.");
            printFileInfo(file);
        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }

    private static boolean deleteFile(File file) {
        if (file == null) {
            System.out.println("No file provided to delete.");
            return false;
        }
        if (!file.exists()) {
            System.out.println("File does not exist: " + file.getAbsolutePath());
            return false;
        }
        boolean deleted = file.delete();
        if (deleted) {
            System.out.println("Deleted the file: " + file.getName());
        } else {
            System.out.println("Failed to delete the file: " + file.getAbsolutePath());
        }
        return deleted;
    }

    private static void writeFile(File file, String content) {
        if (file == null) {
            System.out.println("No file provided to write.");
            return;
        }
        if (content == null) {
            System.out.println("No content provided to write.");
            return;
        }

        try {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                if (!parent.mkdirs()) {
                    System.out.println("Failed to create parent directories: " + parent.getAbsolutePath());
                }
            }

            try (FileWriter fw = new FileWriter(file, false)) { // overwrite mode
                fw.write(content);
            }
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private static void readFile(File file) {
        if (file == null) {
            System.out.println("No file provided to read.");
            return;
        }

        try (FileReader fr = new FileReader(file)) {
            System.out.println("FileReader created successfully.");
            int data;
            while ((data = fr.read()) != -1) {
                char theChar = (char) data;
                System.out.print(theChar);
            }
            System.out.println("\nFileReader closed successfully.");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    static void main(String[] args) {
        System.out.println("FileMain");
        File file = new File("src/temp.txt");
        System.out.println("File created successfully.");
        System.out.println("File exists: " + file.exists());
        System.out.println("File path: " + file.getAbsolutePath());
        // No need to close File, as it does not hold resources like streams
        System.out.println("Enter new file path to create a file:");
        Scanner sc = new Scanner(System.in);
        String newPath = sc.nextLine();
        File file1;
        file1 = createFile(newPath);
        if (file1 != null) {
            System.out.println("Enter content to write to the file:");
            String content = sc.nextLine();
            writeFile(file1, content);
            printFileInfo(file1);
        }
        updateFile(file1, "\n updated content.");
//        deleteFile(file1);

        sc.close();
    }
}