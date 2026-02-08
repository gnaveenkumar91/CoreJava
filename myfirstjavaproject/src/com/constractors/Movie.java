package com.constractors;
//copy constractors

public class Movie {
	String name;
	String hero;
	String heroine;
	String director;
	double budget;
	
	public Movie(String director) {
		System.out.println("one arg ");
		this.director=director;
	}
	//coping one object data into another object
	Movie(Movie m,String hero,double budget){
		System.out.println("two arg constrors");
		this.director=m.director;
		this.hero=hero;
		this.budget=budget;
		
	}
	public Movie(Movie m, String heroine,String name) {
		this.budget=m.budget;
		this.director=m.director;
		this.hero=m.hero;
		this.name=name;
		this.heroine=heroine;
	}

	public static void main(String[] args) {
		System.out.println("main method");
        Movie m=new Movie("sujith");
        m.show();
        Movie m1=new Movie(m,"pspk",46000000.00);//coping one object data into another object
        m1.show();
        Movie m2=new Movie(m1,"priyanka mohan","og");
        m2.show();
	}
	void show() {
		System.out.println("name of the movie : " + name);
		System.out.println("hero of the movie : " + hero);
		System.out.println("herone of the movie : " + heroine);
		System.out.println("director of the movie : " + director);
		System.out.println("budget of the movie : " + budget);
		System.out.println("*********************");
		
	}

}
