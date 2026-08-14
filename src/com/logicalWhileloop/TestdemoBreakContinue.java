package com.logicalWhileloop;

public class TestdemoBreakContinue {

	public static void main(String[] args) {
		
		for(int i=0;i<10;i++) {
			
			if( i==5) {
				break;
			}
			System.out.println("Hello : " + i);
		}
		
		for (int i = 0; i < 10; i++) {

			if (i == 5) {
				continue;
			}
			System.out.println("Hii : " + i);
		}
	}

}
