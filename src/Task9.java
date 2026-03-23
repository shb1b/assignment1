import java.util.Scanner;

public class Task9 {

    public static void perm(char[] a, int index) {

        if (index == a.length) {
            System.out.println(new String(a));
            return;
        }

        for (int i = index; i < a.length; i++) {

            char temp = a[index];
            a[index] = a[i];
            a[i] = temp;

            perm(a, index + 1);

            temp = a[index];
            a[index] = a[i];
            a[i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        perm(s.toCharArray(), 0);
    }
}