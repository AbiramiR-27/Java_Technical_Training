import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        while (t-- > 0) {
            String[] words = sc.nextLine().split(" ");
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < words.length; i++) {
                String w = words[i];
                if (i > 0) sb.append(' ');
                if (isAllUpper(w)) {
                    sb.append(w);
                } else {
                    sb.append(Character.toUpperCase(w.charAt(0)));
                    sb.append(w.substring(1).toLowerCase());
                }
            }
            System.out.println(sb);
        }
    }

    static boolean isAllUpper(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLowerCase(s.charAt(i))) return false;
        }
        return true;
    }
}
