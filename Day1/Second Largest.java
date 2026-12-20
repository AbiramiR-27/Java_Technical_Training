//Second Largest
//Three numbers A, B and C are the inputs. Write a program to find second largest among them.
//Note: Duplicates are handled naturally — if two numbers are equal and largest, the second largest is that same value (as in the median definition).

import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int[] arr = new int[3];
            arr[0] = sc.nextInt();
            arr[1] = sc.nextInt();
            arr[2] = sc.nextInt();
            Arrays.sort(arr);
            System.out.println(arr[1]);
        }
    }
}
