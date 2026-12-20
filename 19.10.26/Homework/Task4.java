import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        System.out.println(countWays(n, false));
    }

    public static int countWays(int n, boolean lastWasTwo) {
        if (n == 0) {
            return 1;
        }

        if (n < 0) {
            return 0;
        }

        if (lastWasTwo) {
            return countWays(n - 1, false);
        }

        return countWays(n - 1, false) + countWays(n - 2, true);
    }
}