import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            int streak = 0;
            boolean happy = false;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    streak++;
                    if (streak > 2) {
                        happy = true;
                        break;
                    }
                } else {
                    streak = 0;
                }
            }
            System.out.println(happy ? "Happy" : "Sad");
        }
    }
}
