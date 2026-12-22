import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            String g = sc.next();
            StringBuilder m = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                m.append(s.charAt(i) == g.charAt(i) ? 'G' : 'B');
            }
            System.out.println(m);
        }
    }
}
