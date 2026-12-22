import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int x = sc.nextInt();
            String s = sc.next();
            int carlsen = 0, chef = 0;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == 'C') carlsen += 2;
                else if (c == 'N') chef += 2;
                else {
                    carlsen++;
                    chef++;
                }
            }
            if (carlsen > chef) System.out.println(60 * x);
            else if (carlsen < chef) System.out.println(40 * x);
            else System.out.println(55 * x);
        }
    }
}
