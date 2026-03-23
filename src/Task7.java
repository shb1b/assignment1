import java.util.Scanner;

public class Task7 {

    public static void spiral(int[][] a, int start, int end, int num) {
        if (start > end) return;

        for (int i = start; i <= end; i++)
            a[start][i] = num++;

        for (int i = start + 1; i <= end; i++)
            a[i][end] = num++;

        for (int i = end - 1; i >= start; i--)
            a[end][i] = num++;

        for (int i = end - 1; i > start; i--)
            a[i][start] = num++;

        spiral(a, start + 1, end - 1, num);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] a = new int[n][n];
        spiral(a, 0, n - 1, 1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }
}
