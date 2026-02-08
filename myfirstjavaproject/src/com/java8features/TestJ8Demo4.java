package com.java8features;
@FunctionalInterface
interface   TestIn4{
	String show(String s);
}
//class TestDemo4 implements TestIn4 {
//
//    @Override
//    public String show(String s) {
//        return s.toUpperCase();
//    }
//}


public class TestJ8Demo4  {

	public static void main(String[] args) {
       System.out.println("main method started");
//       TestIn4 t=(a) -> a.toUpperCase();
        TestIn4 t=a -> a.toUpperCase();
         
//         TestIn4 t=(a) ->{
//        	String name=a.toUpperCase();
//        	return name;
//         };
         
       System.out.println(t.show("Java is simple & java8 is more"));
	}

}
