import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }

            int maxA = maxStreak(a);
            int maxB = maxStreak(b);

            if (maxA > maxB) {
                System.out.println("Om");
            } else if (maxB > maxA) {
                System.out.println("Addy");
            } else {
                System.out.println("Draw");
            }
        }
        scanner.close();
    }

    private static int maxStreak(int[] arr) {
        int current = 0;
        int best = 0;
        for (int x : arr) {
            if (x > 0) {
                current++;
                if (current > best) {
                    best = current;
                }
            } else {
                current = 0;
            }
        }
        return best;
    }
}