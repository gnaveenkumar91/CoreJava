package com.fileio;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileIODemo5 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");
		File f= new File("D:\\jfsb65\\corejava\\naveen\\Test.txt");
		FileReader fr=new FileReader(f);
		try (BufferedReader br = new BufferedReader(fr)) {
			String str=br.readLine();
			while(str!=null) {
				Thread.sleep(1000);
				System.out.println(str);
				str=br.readLine();
			}
		}

	}

}
