import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            String r = sc.next();
            if (s.length() != r.length()) {
                System.out.println("NO");
                continue;
            }
            int[] freq = new int[26];
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i) - 'a']++;
                freq[r.charAt(i) - 'a']--;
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
