package com.pack2;
import com.pack1.Welcome;
                   //protected
public class Hello extends Welcome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Welcome w=new Welcome();//The constructor Welcome() is not visible..>default
       //constructor is public then work
		//Welcome w=new Welcome();
		//protected..>The constructor Welcome() is not visible directly 
		//Welcome w=new Welcome();
		Hello h=new Hello();
		System.out.println(h.name);
	}

}
