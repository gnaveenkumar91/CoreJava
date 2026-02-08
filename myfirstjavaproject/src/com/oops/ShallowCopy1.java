package com.oops;

public class ShallowCopy1 implements Cloneable {

	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println("main method");
		ShallowCopy1 t1=new ShallowCopy1();
			System.out.println(t1);
			ShallowCopy1 t2=(ShallowCopy1) t1.clone();;
			//t2=(ShallowCopy1) t1.clone();
			System.out.println(t2);

	}

}
