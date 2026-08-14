package com.arrays;
//WAP to find total_sum & avg of different subject from a student.  
public class TestDemo4arraysSumandAvg {
	int[] marks= {65,66,67,62,53,60};
	
	public static void main(String[] args) {
		
		TestDemo4arraysSumandAvg t=new TestDemo4arraysSumandAvg();
		
		double total_sum=0;
		double avg=0;
		
		for(int m :t.marks) {
			total_sum=total_sum + m;
			
			avg = total_sum/t.marks.length;
		}
		System.out.println("Total subject marks:"+total_sum);
		System.out.println("Avg of all marks:"+avg);
	}

}
