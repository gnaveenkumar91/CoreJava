package com.stringhandling;
//***
public class TestStrDemo24 {

	public static void main(String[] args) {
		//String str = "java is simple by srikanth sir";
        //String[] words = str.split("\\s");
		String str = "java-is-simple-by-srikanth-sir";
		String[] words = str.split("-",3);
		int count = 0;
		for (String word : words) {
			System.out.println(word);
			count++;
		}

		System.out.println("Total count of word : " + count);

	}

}
