//Sum it Bob received an assignment from his school: he has two numbers A and 
//B, and he has to find the sum of these two numbers.
//Alice, being a good friend of Bob, told him that the answer to this question is C.
//Bob doesn't completely trust Alice and asked you to tell him if the answer given by Alice is correct or not.
//If the answer is correct print "YES", otherwise print "NO" (without quotes).

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for (int i=0;i<n;i++){
		    int a = sc.nextInt();
		    int b = sc.nextInt();
		    int c = sc.nextInt();
		if ((a+b) == c){
		    System.out.println("YES");
		}else{
		    System.out.println("NO");
		}
		}

	}
}