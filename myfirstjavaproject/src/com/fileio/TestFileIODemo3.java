package com.fileio;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TestFileIODemo3 {

	public static void main(String[] args) throws IOException {
		File f= new File("D:\\jfsb65\\corejava\\naveen");
		f.mkdir();
		File f1=new File(f,"Test.txt");
		//f1.createNewFile();
		FileWriter fw=new FileWriter(f1);
		try (BufferedWriter bw = new BufferedWriter(fw)) {
			bw.write("Hello G Naveen Kumar");
			//fw.write('\n');
			bw.newLine();
			bw.write(65);//A
			//fw.write('\n');
			bw.newLine();
			bw.write(100);//d
			//fw.write('\n');
			bw.newLine();
			bw.write('A');//A
			bw.flush();
		}
	}

}
