package com.arrays;
//3D
public class TestArrDemo19 {

	public static void main(String[] args) {
		int[][][] arr= {{{10,20,30},{10,20},{30,90,80}},{{20,30,80},{80}},{{20,90,1},{90,98}}};
		
		for(int[][]a2:arr) {
			for(int[]a1:a2) {
				for(int a:a1) {
					System.out.print(a + " ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
