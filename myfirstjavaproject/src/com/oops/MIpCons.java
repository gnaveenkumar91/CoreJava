package com.oops;
class MI1{
	
	MI1(){
		System.out.println("no arg cons MI1");
	}
}
class MI2 extends MI1{
	
	MI2(){
		System.out.println("no arg cons MI2");
	}
}
//class MI3 extends MI2,MI1{ //sysntax error
//	//super by default
//	MI3(){
//		System.out.println("no arg cons MI3");
//	}
//}
public class MIpCons {

	public static void main(String[] args) {
		
		//MI3 m3=new MI3();
	}

}
