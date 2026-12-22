import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int alice = 0, bob = 0;
            char server = 'A';
            for (int i = 0; i < n; i++) {
                char winner = s.charAt(i);
                if (winner == server) {
                    if (server == 'A') alice++;
                    else bob++;
                } else {
                    server = winner;
                }
            }
            System.out.println(alice + " " + bob);
        }
    }
}
