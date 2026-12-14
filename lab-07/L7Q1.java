import java.io.*;
import java.util.Scanner;

public class L7Q1 {
    public static void main(String[] args) {
        String[][] courses = {
            {"WXES1116", "Programming I"},
            {"WXES1115", "Data Structure"},
            {"WXES1110", "Operating System"},
            {"WXES1112", "Computing Mathematics I"}
        };

        // Store table in binary file
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("coursename.dat"))) {
            for (String[] c : courses) {
                out.writeUTF(c[0]);
                out.writeUTF(c[1]);
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        // Search by user input
        Scanner kb = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String target = kb.nextLine().trim();

        boolean found = false;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("coursename.dat"))) {
            while (true) {
                String code = in.readUTF();
                String name = in.readUTF();
                if (code.equalsIgnoreCase(target)) {
                    System.out.println("Course Name: " + name);
                    found = true;
                    break;
                }
            }
        } catch (EOFException e) {
            if (!found) {
                System.out.println("Course code not found.");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
