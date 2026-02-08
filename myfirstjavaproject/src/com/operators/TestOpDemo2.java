package com.operators;
//assignment or	 compound operators = += -= %= /=
public class TestOpDemo2 {

	public static void main(String[] args) {
		int a=10;
		int b=5;
		
		System.out.println(a);
		System.out.println(b);
		
		int result=0;
	// Lhs variable ,rhs value 
		result=result+2;
	    System.out.println(result);//2
	    
	   //result=result+5.5;//Type mismatch: cannot convert from double to int
	   // result=(int)(result+5.5);
	   // without type cast we can directly calculate using +=
	    result+=5.5;//result=result+5.5
	    System.out.println(result);//7
	    
	    
	    result-=3.5;
	    System.out.println(result);//3
	    
	    
	    result*=4.5;
	    System.out.println(result);//13
	    
	    result%=3;
	    System.out.println(result);//1
	    
	    result/=1;
	    System.out.println(result);//1
	    


	}

}
