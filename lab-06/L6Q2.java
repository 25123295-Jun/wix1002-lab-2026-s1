package WIX1002;

public class L6Q2 {
    public static void main(String[] args) {
        int height = 5;

        for (int i = 1; i <= height; i++) {
            multiPrint(height - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }

        for (int i = 1; i <= height; i++) {
            multiPrint(height - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }
        for (int i = height - 1; i >= 1; i--) {
            multiPrint(height - i, ' ');
            multiPrint(2 * i - 1, '*');
            System.out.println();
        }
    }

    public static void multiPrint(int n, char c) {
        for (int i = 0; i < n; i++) {
            System.out.print(c);
        }
    }
}