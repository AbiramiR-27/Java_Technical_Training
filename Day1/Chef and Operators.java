//Chef And Operators
//Chef has just started Programming, he is in first year of Engineering. Chef is reading about Relational Operators.
//Relational Operators are operators which check relationship between two values. Given two numerical values A and B you need to help chef in finding the relationship between them that is,
//First one is greater than second or, First one is less than second or, First and second one are equal.
//Input
//First line contains an integer T, which denotes the number of testcases. Each of the T lines contain two integers A and B.

//Output
//For each line of input produce one line of output. This line contains any one of the relational operators
//'<' , '>' , '='.import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a < b) {
                System.out.println("<");
            } else if (a > b) {
                System.out.println(">");
            } else {
                System.out.println("=");
            }
        }
    }
}
