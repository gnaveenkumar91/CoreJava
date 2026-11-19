package com.exceptionhandling;
//FilenotFound and Interupted exception
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class TestExCh26 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started");
		try {
			FileReader fr=new FileReader("D:\\movies\\naveen.txt");
			try {
				
				int n=fr.read();
				while(n!=-1) {
					Thread.sleep(200);
					System.out.print((char)n);
					n=fr.read();
				}
				
			} catch (IOException e) {
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		
		System.out.println("main method ende");

	}

}
