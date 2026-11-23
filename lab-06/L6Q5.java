package WIX1002;

import java.util.Random;
import java.util.Scanner;

public class L6Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int score = 0;
        while (true) {
            int n1 = r.nextInt(13);
            int n2 = r.nextInt(13);
            System.out.println("Enter negative to exit");
            int inp = sc.nextInt();
            if (inp < 0) {
                break;
            }
            System.out.println("First num is" + n1 + " Second num is" + n2);
            if (ansCheck(n1, n2, inp)) {
                score += 1;
            }
        }
    }

    public static boolean ansCheck(int a, int b, int c) {
        return (a * b) == c;
    }
}
