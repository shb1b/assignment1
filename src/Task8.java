import java.util.Scanner;

public class Task8 {

    public static void gen(int n, int k, int[] a, int index) {

        if (index == n) {
            for (int i = 0; i < n; i++)
                System.out.print(a[i] + " ");
            System.out.println();
            return;
        }

        for (int i = 1; i <= k; i++) {
            a[index] = i;
            gen(n, k, a, index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] a = new int[n];

        gen(n, k, a, 0);
    }
}