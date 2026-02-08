package com.languagefundamentalsmethods;
import java.util.Scanner;
//return type+argments
//wap to find area of rectngle(length*breadth),circle(PI*r*r),triangle(0.5*b*h),square(side*side)
public class TestDemo8 {
	static double findAreaOfRectangle(double l,double b){
		
		double arRec=l*b;//business logic
		return arRec;
	}
	static double findAreaOfTriangle(double b,double h) {
		return 0.5*h*b;
	}
	static double findAreaOfCircle(double radius) {
		return Math.PI*radius*radius;
	}
	static double findAreaOfSquare(double side) {
		return side *side;
	}

	public static void main(String[] args) {
		System.out.println("main method !");
		Scanner s=new Scanner(System.in);
		
		System.out.println("finding area of rectangle");
		
		System.out.println("enter a length");
		double length=s.nextDouble();
		
		System.out.println("enter a breadth");
		double breadth=s.nextDouble();
		
		double arRec=findAreaOfRectangle(length,breadth);
		System.out.println("area of rectangle"+arRec);
        System.out.println("**********************");
        System.out.println("finding area of triangle");
        System.out.println("enter base");
        double base=s.nextDouble();
        
        System.out.println("enter height");
        double height=s.nextDouble();
        
        double arTri=findAreaOfTriangle(base,height);
        System.out.println("area of triangle : " +arTri);
        
        System.out.println("**********************");
        System.out.println("finding area of circle");
        System.out.println("enter radius : ");
        double r=s.nextDouble();
        double arCir=findAreaOfCircle(r);
        System.out.println("area of circle : " +arCir);
         
        System.out.println("**********************");
        System.out.println("find area of square");
        System.out.println("enter side");
        double side=s.nextDouble(); 
        double arSqu=findAreaOfSquare(side);
        System.out.println("area of square : " +arSqu);
        System.out.println("****************************");

        System.out.println("main method ended");
	}

}
