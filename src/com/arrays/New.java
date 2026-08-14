package com.arrays;

import java.util.Scanner;
import java.util.Stack;

public class New {


	    public static String decode(String str) {

	        Stack<Integer> numberStack = new Stack<>();
	        Stack<StringBuilder> stringStack = new Stack<>();

	        StringBuilder current = new StringBuilder();
	        int number = 0;

	        for (char ch : str.toCharArray()) {

	            // If digit, build complete number
	            if (Character.isDigit(ch)) {
	                number = number * 10 + (ch - '0');
	            }

	            // Opening bracket
	            else if (ch == '[') {
	                numberStack.push(number);
	                stringStack.push(current);

	                number = 0;
	                current = new StringBuilder();
	            }

	            // Closing bracket
	            else if (ch == ']') {

	                int repeat = numberStack.pop();
	                StringBuilder previous = stringStack.pop();

	                for (int i = 0; i < repeat; i++) {
	                    previous.append(current);
	                }

	                current = previous;
	            }

	            // Normal character
	            else {
	                current.append(ch);
	            }
	        }

	        return current.toString();
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Encoded String : ");
	        String input = sc.nextLine();

	        String result = decode(input);

	        System.out.println("Decoded String : " + result);

	        sc.close();
	    }
	}
