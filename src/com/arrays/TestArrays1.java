package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

//ARRAYS : 
//	WHY?
//			TO STRUCTURE THE DATA IN A PROPER WAY WE NEED ARRAYS.
// WHAT IS ARRAY?
//    -Array is an Object in java.
//    - Array is index based( index starts from 0 to n-1),
//       collection of homogeneous(same type) data elements,
//       Storing it into a single variable with fixed size.
//Note: When we work with Object array we can use Hetrogeneous data elements.


/*How can we work with Arrays?
A.Here we need to follow some steps:
	
	step1: Declaration (LHS)
	int [] arr;, int[] numbers;
	
	step2: Creation (RHS)
	numbers=new int[5]; --> size=5, index 0 to 4
	
	step3: Initialization -->storing the values
	numbers[0]=21;
	numbers[1]=22;
	numbers[2]=23;
	numbers[3]=24;
	numbers[4]=25;
	
	step4: Representation -->Accessing or Printing the values
	
	for(int i=0;i<numbers.length;i++){
		System.out.println(numbers[0]);
	}
	--------------------------------------
	System.out.println(numbers[0]);
	System.out.println(numbers[1]);
	System.out.println(numbers[2]);
	System.out.println(numbers[3]);
	System.out.println(numbers[4]);
	
	*/
public class TestArrays1 {

//WAP to print 5 ages using arrays..
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//Declaration
		int[] ages;
		
		//Creation
		ages=new int[5];  // n=5 index=0 1 2 3 4 
		
		//Initialization
		ages[0]=21;
		ages[1]=22;
		ages[2]=23;
		ages[3]=24;
		ages[4]=25;
		
		//Representation with for loop
		for(int i=0;i < ages.length;i++) {
			System.out.print(ages[i] + " ");
		}
		
		//Representation with enhanced for loop or for each loop
		for(int age : ages) {
			System.out.println(age + " ");
		}
		
		System.out.println(Arrays.toString(ages));
		
		int[] a= {1,2,3};
		a[1]=10;
	//	a[3]=50;
		System.out.println(a[1]);
	}

}
