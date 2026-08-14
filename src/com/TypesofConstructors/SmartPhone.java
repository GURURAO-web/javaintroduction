package com.TypesofConstructors;

public class SmartPhone {

		int p_id=100;
		String p_name="rao";
		String brand="oppo";
		double price=100000.0;
		float warranty=5.5f;
		
		SmartPhone(){
			this(101,"samsung","samsung",45000.0,2.5f);
		}
		SmartPhone(int p_id,String p_name,String brand, double price, float warranty){
			this.p_id=p_id;
			this.p_name=p_name;
			this.brand=brand;
			this.price=price;
			this.warranty=warranty;
			System.out.println("parametarized construction from smartphone");
			
		}
		public static void main(String[] args) {
			System.out.println("main method from smartphone");
			SmartPhone s1=new SmartPhone();
			s1.display();
			SmartPhone s=new SmartPhone(1, "iphone","samsung",60000.0,2.7f);
			s.display();
	}
		void display() {
			System.out.println("product id :"+p_id);
			System.out.println("product name :"+p_name);
			System.out.println("brand :"+brand);
			System.out.println("price :"+price);
			System.out.println("warranty :"+warranty);
		}

}

class Phone extends SmartPhone{
	Phone(){
		this(9,"karthik","vivo",5668.9,6.7f);
	}
	Phone(int p_id, String p_name, String brand, double price, float warranty){
		
		this.p_id=p_id;
		this.p_name=p_name;
		this.brand=brand;
		this.price=price;
		this.warranty=warranty;
		
		System.out.println("parametarized constructor from phone");
	}
	public static void main(String[] args) {
		System.out.println("main method from phone");
		Phone p=new Phone(2,"hemanth","redmi",75000.0,3.5f);
		p.display();
	}
	void display() {
		System.out.println("product id :"+this.p_id);
		System.out.println("product name :"+this.p_name);
		System.out.println("brand :"+this.brand);
		System.out.println("price :"+this.price);
		System.out.println("warranty :"+this.warranty);
		System.out.println("product id :"+super.p_id);
		System.out.println("product name :"+super.p_name);
		System.out.println("brand :"+super.brand);
		System.out.println("price :"+super.price);
		System.out.println("warranty :"+super.warranty);
	}
}