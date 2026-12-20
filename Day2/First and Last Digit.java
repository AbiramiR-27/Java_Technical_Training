import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int last = n % 10;
            int first = n;
            while (first >= 10) {
                first /= 10;
            }
            System.out.println(first + last);
        }
    }
}
