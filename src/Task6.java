import java.util.Scanner;

public class Task6 {

    public static void reverse(int n, Scanner sc) {
        if (n == 0) return;
        String s = sc.nextLine();
        reverse(n - 1, sc);
        System.out.println(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n: ");
        int n = Integer.parseInt(sc.nextLine());

        System.out.println("strings:");
        reverse(n, sc);
    }
}