package com.logicalstatements1.whileloops;

/*A happy number is a number that eventually reaches 1 when replaced by the sum of the squares of its digits repeatedly. If it loops endlessly in a cycle that does not include 1, it's called an unhappy or sad number.
 How It Works
Take a number, say :
1. 	1^2 + 9^2 = 1 + 81 = 82
2. 	8^2 + 2^2 = 64 + 4 = 68
3. 	6^2 + 8^2 = 36 + 64 = 100
4. 	1^2 + 0^2 + 0^2 = 1 + 0 + 0 = 1
Since we reached 1, 19 is a happy number.*/
import java.util.Scanner;

public class HappyNumber {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		boolean stop=false;
		while(!stop) {
			int sum=0;
			int r=0;
			while(n>0) {
				r=n%10;
				n=n/10;
				sum=sum+(r*r);
				
			}
			if(sum==1) {
				System.out.println("Happy Number");
				stop=true;
			} else if (sum == 4) {   // 4 indicates a loop → unhappy number
				System.out.println("Not a Happy Number");
				stop = true;
			}
			
			n=sum;
		
		}

	}

}
