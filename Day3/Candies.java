import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            Map<Integer, Integer> freq = new HashMap<>();
            boolean possible = true;
            for (int i = 0; i < 2 * n; i++) {
                int val = sc.nextInt();
                int count = freq.getOrDefault(val, 0) + 1;
                freq.put(val, count);
                if (count > 2) {
                    possible = false;
                }
            }
            System.out.println(possible ? "Yes" : "No");
        }
    }
}
