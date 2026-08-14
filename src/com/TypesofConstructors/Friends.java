package com.TypesofConstructors;

public class Friends {
	
	int no;
	String name;
	int height;
	float weight;
	String location;
	
	Friends(){
		this(101,"krishna");
	}
	Friends(int no, String name){
		this(no,name,5);
	}
	
	Friends(int no, String name, int height){
		this(no,name,height,65);
	}
	Friends(int no,String name,int height,float weight){
		this(no,name,height,weight,"hitech");
	}
	Friends(int no,String name,int height, float weight,String location){
		this.no=no;
		this.name=name;
		this.height=height;
		this.weight=weight;
		this.location=location;
		
	}

	public static void main(String[] args) {
		
		Friends f=new Friends() ;
		f.friendsinfo();
		
		Friends f1=new Friends(1,"guru") ;
		f1.friendsinfo();
		
		Friends f2=new Friends(2,"hemanth",6) ;
		f2.friendsinfo();
		
		Friends f3=new Friends(3,"rao",5,55) ;
		f3.friendsinfo();
		
		Friends f4=new Friends(4,"deva",7,77,"madhapur") ;
		f4.friendsinfo();
		
	}
	
	void friendsinfo() {
		System.out.println("friend no : " + no);
		System.out.println("name : " + name);
		System.out.println("hieght : " + height);
		System.out.println("weight : " + weight);
		System.out.println("location : " + location);
		System.out.println("-----------------------------");
	}

}
