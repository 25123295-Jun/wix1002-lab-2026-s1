import java.io.*;
import java.util.Scanner;

public class L7Q3 {
    public static void main(String[] args) {
        try (
            Scanner in = new Scanner(new FileInputStream("input.txt"));
            PrintWriter out = new PrintWriter(new FileOutputStream("reverse.txt"))
        ) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                String reversed = new StringBuilder(line).reverse().toString();
                out.println(reversed);
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
