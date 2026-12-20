//Valid Triangles
//Write a program to check whether a triangle is valid or not, when the three angles of the triangle are the inputs. A triangle is valid if the sum of all the three angles is equal to 180 degrees.
//Input Format
//The first line contains an integer T, the total number of testcases. Then T lines follow, each line contains three angles A, B and C, of the triangle separated by space.
//Output Format
//For each test case, display 'YES' if the triangle is valid, and 'NO', if it is not, in a new line.import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if (a > 0 && b > 0 && c > 0 && (a + b + c == 180)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
