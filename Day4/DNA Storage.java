import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i += 2) {
                char a = s.charAt(i);
                char b = s.charAt(i + 1);
                if (a == '0' && b == '0') sb.append('A');
                else if (a == '0' && b == '1') sb.append('T');
                else if (a == '1' && b == '0') sb.append('C');
                else sb.append('G');
            }
            System.out.println(sb);
        }
    }
}
