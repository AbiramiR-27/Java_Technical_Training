import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            char[] digits = s.toCharArray();
            int carry = 1;
            for (int i = digits.length - 1; i >= 0 && carry > 0; i--) {
                int sum = (digits[i] - '0') + carry;
                digits[i] = (char) ('0' + (sum % 10));
                carry = sum / 10;
            }
            if (carry > 0) {
                System.out.println("1" + new String(digits));
            } else {
                System.out.println(new String(digits));
            }
        }
    }
}
