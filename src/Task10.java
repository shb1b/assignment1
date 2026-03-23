import java.util.Scanner;

public class Task10 {
    public static boolean isPowerOfTwo(int n) {

        if (n == 1) return true;
        if (n <= 0 || n % 2 != 0) return false;

        return isPowerOfTwo(n / 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n:");
        int n = sc.nextInt();

        if (isPowerOfTwo(n)) {
            System.out.println("is a power of two");
        }
        else {
            System.out.println("is not a power of two");
        }
    }
}

