package com.imp;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public  class ESerializable implements Serializable {
	int id=1;
	String name="Naveen";
	transient String password="Naveen@123";

	public static void main(String[] args) throws IOException {
		
		ESerializable e=new ESerializable();
		
		FileOutputStream f=new FileOutputStream("D:\\jfsb65\\corejava\\naveen\\nav.emp");
		ObjectOutputStream o=new ObjectOutputStream(f);
		o.writeObject(e);
		
	}

}
