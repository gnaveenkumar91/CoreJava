package com.fileio;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

//serilizable

class Employee implements Serializable{
	String name="Naveen";
	transient String password="Naveen@123";
}
public class TestFileIODemo7 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		Employee emp=new Employee();
		//serilization
		FileOutputStream fos=new FileOutputStream("D:\\jfsb65\\corejava\\naveen\\emp.serve");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(emp);
	
	}

}
