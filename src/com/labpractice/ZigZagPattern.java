package com.labpractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ZigZagPattern {

	public static boolean isPrime(int number) {
		if(number < 2) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(number);i++) {
			if(number % i ==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int rows=sc.nextInt();
		
		int totalNumbers=rows * (rows + 1)/2;
		
		List<Integer> nonPrimeList=new ArrayList<>();
		int currentNumber = 1;
		while(nonPrimeList.size() < totalNumbers) {
			if(!isPrime(currentNumber)) {
				nonPrimeList.add(currentNumber);
			}
			currentNumber++;
		}
		int index=0;
		
		System.out.println("\nPattern\n");
		
		for(int row=1;row<=rows;row++) {
			List<Integer> currentRow = new ArrayList<>();
			
			for(int column=1;column<=row;column++) {
				currentRow.add(nonPrimeList.get(index));
				index++;
			}
			
			if(row % 2==0) {
				Collections.reverse(currentRow);
			}
			for(int value:currentRow) {
				System.out.print(value + " ");
			}
			System.out.println();
		}
	}

}
