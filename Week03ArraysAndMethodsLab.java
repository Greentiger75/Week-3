
	//
	// Copyright (c) 2023 Promineo Tech
	// Author:  Promineo Tech Academic Team
	// Subject: Arrays & Methods
	// Java Week 03 Lab
	//
	package week03;

import java.util.Arrays;

public class Week03ArraysAndMethodsLab {

		public static void main(String[] args) {
				
			//
			// Arrays:
			//
			
			// 1. Create an array with the following values 1, 5, 2, 8, 13, 6
		int[] numbers = new int[6];	
			numbers[0] = 1;
			numbers[1] = 5;
			numbers[2] = 2;
			numbers[3] = 8;
			numbers[4] = 13;
			numbers[5] = 6;
			// 2. Print out the first element in the array
		System.out.println(numbers[0]);
			
			// 3. Print out the last element in the array without using the number 5
		System.out.println(numbers[numbers.length-1]);	
			
			// 4. Print out the element in the array at position 6, what happens?
		System.out.println(numbers[5]);
			
			// 5. Print out the element in the array at position -1, what happens?
		//System.out.println(numbers[-1]);
				
			// 6. Write a traditional for loop that prints out each element in the array
		for (int i = 0; i < numbers.length; i++) { 
			System.out.println(numbers[i]);
		}
				
			// 7. Write an enhanced for loop that prints out each element in the array
		//for (int number : numbers) {
			//System.out.println(number);
		//}
			
			// 8. Create a new variable called sum, write a loop that adds 
			//			each element in the array to the sum
		 
		int sum = 0;
		for (int i = 0; i < numbers.length; i++) {
	            sum += numbers[i];
	        }

	        System.out.println(sum);
	       
	    
	
				
			// 9. Create a new variable called average and assign the average value of the array to it
	        int average = sum / numbers.length;
			System.out.println(average);
			// 10. Write an enhanced for loop that prints out each number in the array 
			//			only if the number is odd
			
			for  (int num : numbers) {
				if (num % 2 == 1) {
					System.out.println(num);
				}
			}
			//System.out.println(number);
			// 11. Create an array that contains the values "Sam", "Sally", "Thomas", and "Robert"
			String[] names = {"Sam", "Sally", "Thomas", "Robert"};
			
			// 12. Calculate the sum of all the letters in the new array
			int total = 0;
			for (String name : names) {
				total += name.length();
			}
			System.out.println(total);

			//
			// Methods:
			//
			
			// 13. Write and test a method that takes a String name and prints out a greeting. 
			//			This method returns nothing.
			String nam = "Sally";
			greet(nam);
			
			// 14. Write and test a method that takes a String name and  
			//			returns a greeting.  Do not print in the method.
			System.out.println(greeting(nam));
			
			// Compare method 13 and method 14:  
			//		a. Analyze the difference between these two methods.
			//		b. What do you find? 
			//		c. How are they different?
			
			
			// 15. Write and test a method that takes a String and an int and 
			//			returns true if the number of letters in the string is greater than the int
			System.out.println( greater("String", 5));
			
			
			// 16. Write and test a method that takes an array of string and a string and 
			//			returns true if the string passed in exists in the array
			String[] blank1 = new String[4];
			blank1[0] = "Stacy";
			blank1[1] = "William";
			blank1[2] = "Janet";		
			blank1[3] = "Bruce";
			System.out.println("Q 16 " + userName(blank1, "John"));
			
			// 17. Write and test a method that takes an array of int and 
			//			returns the smallest number in the array
			int ages[] = {20, 22, 18, 35, 48, 26, 87, 70, 4};
			System.out.println("q 17 \t The lowest age in the array is " + minimum(ages));
			
			// 18. Write and test a method that takes an array of double and 
			//			returns the average
			double[] numArray = {45.3, 67.5, -45.6, 20.34, 33.0, 45.6};
			System.out.format("%.2f\n", averageDub(numArray));
			//System.out.println();		

			// 19. Write and test a method that takes an array of Strings and 
			//			returns an array of int where each element
			//			matches the length of the string at that position
			System.out.println("Q 19 \t " + Arrays.toString( stringToInt(blank1)));
					
			// 20. Write and test a method that takes an array of strings and 
			//			returns true if the sum of letters for all strings with an even amount of letters
			//			is greater than the sum of those with an odd amount of letters
			
			System.out.println(oddOrEven(blank1));
		
			// 21. Write and test a method that takes a string and 
			//			returns true if the string is a palindrome
			String pal = "radars";
			System.out.println(isPalindrome(pal));
			
		} // End of main *************************************
		

		
		// Method 13:
		public static void greet(String nam) {
			
			System.out.println("Hello there " + nam);
		}
		
		// Method 14:
		public static String greeting(String nam) {
			return ("Hello there" + " " + nam);
		}
		
		// Method 15:
		public static boolean greater(String str, int i) {
			if (i > str.length()) {
				return true;
			}else {
				return false;
			}
		}
		
		// Method 16:
		public static boolean userName(String[] names, String str) {
		boolean result = false;
			for (String name : names) {
			if 	(str == name) {
				result = true;
			}  
				result = false;
			
		}
		return result;
		}
		// Method 17:
		public static int minimum(int[] ages) {
			int lowestAge = ages[0];
			for (int age : ages) {
				if (lowestAge > age) {
					lowestAge = age; 
				}
			}
			return lowestAge;
		}
		// Method 18:
		public static double averageDub(double[] numArray) {
			double sum =0.0;
			 for (double num: numArray) {
				           sum += num;
		      }      
			 double average = sum / numArray.length;
		      return average;
		}
		
		// Method 19:
		public static int[] stringToInt(String[] string) {
			int[] numbers = new int [string.length];
			for (int i = 0; i < string.length; i++) {
			numbers[i] = string[i].length();
			}
			return numbers;
		}
		
		// Method 20:
		public static boolean oddOrEven(String[] blank1) {
				int sum = 0;
				boolean result = false;
			for (int i = 0; i < blank1.length; i++) {
				sum += blank1[i].length();
				
			}
			if (sum % 2 == 0) {
				result = true;
			} else {
				result = false;
			}
			return result;
		}
		
		// Method 21:
	public static boolean isPalindrome(String str) {
		String revStr = "";
	for (int i = str.length() - 1; i >= 0; i--) {
		revStr += str.charAt(i);
	}
	return revStr.equalsIgnoreCase(str);
	}
		
	} // end of class

