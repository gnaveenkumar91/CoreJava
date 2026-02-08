package com.logicalstatements1.whileloops;

import java.util.Scanner;
/*a magic number can refer to a number whose digits eventually sum to 1.
✨ Example:
Take :
• 	5 + 5 = 10
• 	1 + 0 = 1 → Magic number!*/

public class MagicNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int n = sc.nextInt();
		int q = 0;
		int r = 0;
		int sum = 0;
		while (n > 0) {
			r = n % 10;//55%10-->5
			
			sum = sum + r;
			
			n = n / 10;
			
		}
		while(sum>0) {
			 q=sum%10;
			sum+=q;
			sum/=10;
			
		}
		System.out.println(q);

		if (q==1) {
			System.out.println("magic number");
		} else {
			System.out.println("not  magic number");
		}
	}

}
