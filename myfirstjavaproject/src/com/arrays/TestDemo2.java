package com.arrays;

public class TestDemo2 {

	public static void main(String[] args) {
//		int a;
//		System.out.println(a);//The local variable a may not have been initialized
        
		int[] numbers=new int[5];//0 1 2 3 4 
        System.out.println(numbers);//address of the array
        numbers[0]=10;
        numbers[1]=20;
        numbers[2]=20;
        numbers[3]=20;
        numbers[4]=20;
  //      numbers[5]=20;
        for(int i=0;i<numbers.length;i++) {
        	System.out.println(numbers[i]);
        }
	}

}
