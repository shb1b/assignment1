import java.util.Scanner;

public class Task2 {

    public static int sumArray(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sumArray(arr, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(sumArray(arr, n));
    }
}