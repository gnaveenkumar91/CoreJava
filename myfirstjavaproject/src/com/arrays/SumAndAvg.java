package com.arrays;
//WAP sum and avg in given array
public class SumAndAvg {

	public static void main(String[] args) {
		int marks[]= {90,87,97,95,57};
		System.out.println(marks);
		
		double sum=0;
		double avg=0;
		for(int i=0;i<marks.length;i++) {
			//System.out.println(marks[i]);
			sum=sum+marks[i];
		
			
		}
		avg=sum/marks.length;
		System.out.println("find sum of the marks : " +sum);
		System.out.println("find avg of the marks : " +avg);
		

	}

}
