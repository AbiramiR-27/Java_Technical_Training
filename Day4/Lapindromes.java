import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
            int[] freq = new int[26];
            for (int i = 0; i < n / 2; i++) {
                freq[s.charAt(i) - 'a']++;
                freq[s.charAt(n - 1 - i) - 'a']--;
            }
            boolean ok = true;
            for (int f : freq) {
                if (f != 0) {
                    ok = false;
                    break;
                }
            }
            System.out.println(ok ? "YES" : "NO");
        }
    }
}
