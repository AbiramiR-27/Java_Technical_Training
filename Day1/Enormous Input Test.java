//Enormous Input Test
//You are given N integers. Find the count of numbers divisible by K.
//Input Format
//The input begins with two positive integers N, K. The next N lines contains one positive integer each denoted by A.
//Output Format
//Output a single number denoting how many integers are divisible by K.

import java.io.*;
import java.util.*;

class Codechef {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int count = 0;
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(br.readLine().trim());
            if (num % k == 0) {
                count++;
            }
        }
        System.out.println(count);
    }
}
