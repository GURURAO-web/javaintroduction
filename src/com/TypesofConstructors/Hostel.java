package com.TypesofConstructors;

public class Hostel {
	
	int room;
	String user;
	String food;
	double fee;
	String location;
	
	Hostel(){
		this(101,"friends");
		System.out.println("no arg constructor");
		
	}
	
	Hostel(int room, String user){
		this(room,user,"biriyani");
		}
	
	Hostel(int room, String user,String food){
		this(room,user,food,45000.0);
	}
	
	Hostel(int room,String user,String food, double fee){
		this(room,user,food,fee,"kukatpally");
		
	}
	public Hostel(int room, String user, String food, double fee, String location) {
		this.room = room;
		this.user = user;
		this.food = food;
		this.fee = fee;
		this.location = location;
	}
	
	public static void main(String[] args) {
		
		Hostel h=new Hostel();
		h.hostelinfo();
		
		Hostel h1=new Hostel(1,"guru");
		h1.hostelinfo();
		
		Hostel h2=new Hostel(2,"hemanth","baghara");
		h2.hostelinfo();
		
		Hostel h3=new Hostel(3,"rao","pulao",5000.00);
		h3.hostelinfo();
		
		Hostel h4=new Hostel(4,"krishna","dosa",20000.0,"kphb");
		h4.hostelinfo();

	}
	

	void hostelinfo() {
		System.out.println("rooms : " + room);
		System.out.println("user name : " + user);
		System.out.println("food : " + food);
		System.out.println("fee : " + fee);
		System.out.println("location : " + location);
		System.out.println("--------------------------");
	}

}
