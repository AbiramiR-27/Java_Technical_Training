import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] freshness = new int[n];
            int[] cost = new int[n];
            for (int i = 0; i < n; i++) freshness[i] = sc.nextInt();
            for (int i = 0; i < n; i++) cost[i] = sc.nextInt();
            int total = 0;
            for (int i = 0; i < n; i++) {
                if (freshness[i] >= x) {
                    total += cost[i];
                }
            }
            System.out.println(total);
        }
    }
}
