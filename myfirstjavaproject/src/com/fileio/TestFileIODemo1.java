package com.fileio;
import java.io.File;
import java.io.IOException;
public class TestFileIODemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f= new File("D:\\jfsb65\\corejava\\file1.txt");
		if(!f.exists()) { 
		boolean status=f.createNewFile();
		
			if(status) {
				System.out.println("file has been created");
			}else {
				System.out.println("sometheng went wrong or file  already exists");
			}
		}else {
			System.out.println("give other name");
		}
		System.out.println(f.canRead());
		System.out.println(f.canExecute());
		System.out.println(f.canWrite());
		
		System.out.println(f.getAbsolutePath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalPath());
		
		System.out.println("---------------");
		System.out.println(f.getTotalSpace());
		System.out.println(f.getFreeSpace());
		System.out.println(f.getUsableSpace());
		
		System.out.println("------------------------");
		System.out.println(f.isDirectory());
		System.out.println(f.isFile());
		
		System.out.println("--------------");
		File f1= new File("D:\\jfsb65\\corejava");
		System.out.println(f1.isDirectory());
		System.out.println(f1.isFile());

//		boolean status1=f.delete();
//		if(status1) {
//			System.out.println("file has been deleted successfully");
//		}else {
//			System.out.println("something went wrong");
//		}
       System.out.println("main method started");
	}

}
