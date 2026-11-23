package WIX1002;

import java.util.Arrays;
import java.util.Scanner;

public class L6Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];
        System.out.println("Enter 10 integers");
        for (int i = 0; i < 10; i++) {
            num[i] = sc.nextInt();
        }
        reverse(num);
        System.out.println("Reversed elements: " + Arrays.toString(num));
    }

    public static void reverse(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int reversed = 0;
            while (num != 0) {
                reversed = reversed * 10 + (num % 10);
                num /= 10;
            }
            arr[i] = reversed;
        }
    }
}
