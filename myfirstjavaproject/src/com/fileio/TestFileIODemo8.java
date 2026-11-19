package com.fileio;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

//deserization
public class TestFileIODemo8 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
      System.out.println("main ethod started");
      FileInputStream fis=new FileInputStream("D:\\\\jfsb65\\\\corejava\\\\naveen\\\\emp.serve");
      ObjectInputStream ois=new ObjectInputStream(fis);
      Employee emp=(Employee)ois.readObject();//claasnotfoundxception
      System.out.println(emp.name);
      System.out.println(emp.password);
	}

}
