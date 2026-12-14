import java.io.*;

public class L7Q5 {
    public static void main(String[] args) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("person.dat"))) {
            int n = in.readInt();
            String[] names = new String[n];
            int[] ages = new int[n];
            char[] genders = new char[n];

            for (int i = 0; i < n; i++) {
                names[i] = in.readUTF();
                ages[i] = in.readInt();
                genders[i] = in.readChar();
            }

            // Bubble sort ascending by name
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                        String tmpName = names[j];
                        names[j] = names[j + 1];
                        names[j + 1] = tmpName;

                        int tmpAge = ages[j];
                        ages[j] = ages[j + 1];
                        ages[j + 1] = tmpAge;

                        char tmpGender = genders[j];
                        genders[j] = genders[j + 1];
                        genders[j + 1] = tmpGender;
                    }
                }
            }

            for (int i = 0; i < n; i++) {
                String genderStr = (genders[i] == 'M') ? "Male" : "Female";
                System.out.printf("%-20s %-5d %s%n", names[i], ages[i], genderStr);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
