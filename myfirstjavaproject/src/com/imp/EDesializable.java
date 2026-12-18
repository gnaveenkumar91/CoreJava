package com.imp;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class EDesializable {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream f=new FileInputStream("D:\\jfsb65\\corejava\\naveen\\nav.emp");
        ObjectInputStream o=new ObjectInputStream(f);
        ESerializable e= (ESerializable) o.readObject();
        
        System.out.println(e.id);
        System.out.println(e.name);
        System.out.println(e.password);
	}

}
