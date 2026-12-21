import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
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

            int maxA = Integer.MIN_VALUE;
            int maxB = Integer.MIN_VALUE;
            int count = 0;

            for (int i = 0; i < n; i++) {
                if (a[i] > maxA) {
                    maxA = a[i];
                }
                if (b[i] > maxB) {
                    maxB = b[i];
                }
                if (maxA == maxB) {
                    count++;
                }
            }

            System.out.println(count);
        }
        scanner.close();
    }
}