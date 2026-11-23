package WIX1002;

public class L6Q6 {
    public static void main(String[] args) {
        int count = 0;
        int n = 2;
        while (count < 20) {
            if (pPrimeCheck(n)) {
                System.out.print(n + " ");
                count++;
            }
            n++;
        }
        count = 0;
        n = 2;
        while (count < 20) {
            if (emCheck(n)) {
                System.out.print(n + " ");
                count++;
            }
            n++;
        }
        System.out.println();
}
public static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static int reverse(int n) {
        int rev = 0;
        while (n != 0) {
            rev = rev * 10 + (n % 10);
            n /= 10;
        }
        return rev;
    }

    public static boolean pPrimeCheck(int n) {
        return prime(n) && (n == reverse(n));
    }

    public static boolean emCheck(int n) {
        int rev = reverse(n);
        return prime(n) && (n != rev) && prime(rev);
    }
}
