import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int first = Integer.MIN_VALUE;
            int second = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                int val = sc.nextInt();
                if (val > first) {
                    second = first;
                    first = val;
                } else if (val > second && val < first) {
                    second = val;
                }
            }
            System.out.println(first + second);
        }
    }
}
