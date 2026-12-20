import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        System.out.println(minBatteries(n));
    }

    public static int minBatteries(int n) {
        int[] a = new int[n + 1];

        a[0] = 0;

        for (int i = 1; i <= n; i++) {
            a[i] = a[i - 1] + 1;

            if (i >= 4) {
                a[i] = Math.min(a[i], a[i - 4] + 1);
            }

            if (i >= 6) {
                a[i] = Math.min(a[i], a[i - 6] + 1);
            }
        }

        return a[n];
    }
}