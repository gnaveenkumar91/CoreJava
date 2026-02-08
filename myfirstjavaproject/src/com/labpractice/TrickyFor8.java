package com.labpractice;
public class TrickyFor8 {
	  public static void main(String[] args) {
//	    int count = 0;
//	    for (;;) {
//	      System.out.println("Hello " + count);
//	      if (++count == 5) break;
//	    }
		  
			/*
			 * for (int i = 10; i >= 1; i--) { System.out.print(i + " "); }
			 */
		  
			/*
			 * int i = 1; while (true) { System.out.println("Loop count: " + i); break; i++;
			 * }
			 */
		  
//	  int num = 1234, sum = 0;
//	    while (num > 0) {
//	      sum += num % 10;
//	      num /= 10;
//	    }
//	    System.out.println(sum);
//	  }
		  int i = 1, j = 1;
		    while (i <= 3) {
		      j = 1;
		      while (j <= i) {
		        System.out.print("* ");
		        j++;
		      }
		      System.out.println();
		      i++;
		    }
	  }
}