package com.TypesofConstructors;

public class Movie {
	String director;
	String producer;
	String hero;
	String heroine;
	double budget;
	String movieName;
	
	Movie(){
		System.out.println("no arg constructor");
	}
	Movie(String director){
		System.out.println("one arg constructor");
		this.director=director;
	}
	Movie(Movie m, String producer){
		this.director=m.director;
		this.producer=producer;
	}
	Movie(Movie m, String hero, String heroine){
		this.director=m.director;
		this.producer=m.producer;
		this.hero=hero;
		this.heroine=heroine;
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		
		Movie m=new Movie();
		m.movieinfo();
		
		Movie m1=new Movie("rajamouli");
		m1.movieinfo();
		
		Movie m2=new Movie(m1,"mytri movies");
		m2.movieinfo();
		
		Movie m3=new Movie(m2,"Ram charan","Jahnavi");
		m3.movieinfo();
	}
	void movieinfo() {
		System.out.println("name of the director : " + director);
		System.out.println("name of the producer : " + producer);
		System.out.println("name of the hero : " + hero);
		System.out.println("name of the heroine : " + heroine);
		System.out.println("name of the budget : " + budget);
		System.out.println("name of the moviename : " + movieName);
		System.out.println("--------------------------");
	}
}
