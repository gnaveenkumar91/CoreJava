package com.labpractice;

public class TestDemo2 {
	static int totalamount=100;
	static int cost=7;
	static int nopencil=totalamount/cost;
    static int remamount=totalamount%cost;

	public static void main(String[] args) {
		
		System.out.println("no of pencils bought " + nopencil);
		System.out.println("remaing amount" + remamount);

	}

}
