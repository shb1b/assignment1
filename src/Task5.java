import java.util.Scanner;

public class Task5 {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;
        int x = sc.nextInt();
        reverse(n - 1, sc);
        System.out.print(x + " ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = sc.nextInt();

        System.out.println("numbers:");
        reverse(n, sc);
    }
}
