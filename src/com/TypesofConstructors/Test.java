package com.TypesofConstructors;

public class Test {
	int id=101;
	String company="tcs";
	Test(){
		System.out.println("no arg constructor from test class");
	}
	void parentMethod() {
		System.out.println("parent class method");
	}
	public static void main(String[] args) {

	}

}

class Example extends Test{
	int id;
	String name;
	
	Example(){
		this(101,"guru");
		System.out.println("no arg constructor from example class");
	}
	Example(int id, String name){
		super();
		this.id=id;
		this.name=name;
		System.out.println("parametarized from example");
	}
	void show() {
		this.display();
	}
	void display() {
		System.out.println("id : " + id);
		System.out.println("name : " + name);
	}
	void receiveObject(Example e) {
		System.out.println("receive object : "+e.name);
		System.out.println("receive object : "+ e.id);
	}
	void passtoMethod() {
		receiveObject(this);
	}
	Example(Example e){
		System.out.println("object passed to constructor : "+e.id);
		System.out.println("object passed to constructor : "+e.name);
	}
	void passtoConstructor() {
		Example e=new Example(this);
	}
	Example getObject() {
		return this;
	}
	void accessParentVariable() {
		System.out.println("child id : " + this.id);
		System.out.println("parent id : " + super.id);
		System.out.println("parent company : " + super.company);
	}
	void callparentMethod() {
		super.parentMethod();
	}
}
class Karthik{
	public static void main(String[] args) {
		Example e=new Example();
		System.out.println("this invokes current class method");
		e.show();
		System.out.println("passing this to a method");
		e.passtoMethod();
		System.out.println("passing this to a constructor");
		e.passtoConstructor();
		System.out.println("returning current object using this");
		Example obj=e.getObject();
		obj.display();
		System.out.println("accessing parent variable using super");
		e.accessParentVariable();
		System.out.println("calling parent method using super");
		e.callparentMethod();
		
	}
	
}

