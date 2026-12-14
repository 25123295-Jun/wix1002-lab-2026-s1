import java.io.*;
import java.util.Scanner;

public class L7Q4 {
    public static void main(String[] args) {
        int chars = 0, words = 0, lines = 0;

        try (Scanner in = new Scanner(new FileInputStream("input.txt"))) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                lines++;
                chars += line.length();
                if (!line.trim().isEmpty()) {
                    words += line.split(" ").length;
                }
            }
            System.out.println("Characters: " + chars);
            System.out.println("Words: " + words);
            System.out.println("Lines: " + lines);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
