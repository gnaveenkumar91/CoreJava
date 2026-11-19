package com.arrays;
//sum of the elements in a given array and find avg..?
public class TestArrDemo4 {

	public static void main(String[] args) {
		int[] marks= {90,80,80,85,98,45};
		System.out.println(marks);
		double sum=0;
		double avg=0;
		for(int i=0;i<marks.length;i++) {
			sum=sum+marks[i];
		}
		
		avg=sum / marks.length;
		
		System.out.println("find sum of elements : "+sum);
		System.out.println("find avg of elements : "+avg);
	}

}
