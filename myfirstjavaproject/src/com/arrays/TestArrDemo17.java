package com.arrays;

import java.util.HashSet;
import java.util.Set;

//print  duplicate elements:brute force methodology
public class TestArrDemo17 {

	public static void main(String[] args) {
		System.out.println("main method started");
		int[] arr= {1,2,3,4,5,6,2,1,3,2};
		
//		for(int i=0;i<arr.length;i++) {
//			for(int j=i+1;j<arr.length;j++) {
//				if(arr[i]==arr[j]){
//					System.out.print(arr[j] + " ");
//				}
//			}
//		}

		Set<Integer>s=new HashSet<>();
		for(int a:arr) {
			if(!s.add(a)) {
				System.out.print(a + " ");
			}
		}
		System.out.println();
		System.out.println(s);
	}

}
