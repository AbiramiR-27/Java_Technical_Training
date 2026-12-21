import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] d = new int[n];
            for (int i = 0; i < n; i++) {
                d[i] = sc.nextInt();
            }
            boolean ok = true;
            for (int i = 1; i < n; i++) {
                if (d[i] < d[i - 1]) {
                    ok = false;
                    break;
                }
            }
            System.out.println(ok ? "Yes" : "No");
        }
    }
}
