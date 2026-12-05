package com.heg.recursion;

public class P015_Test {
	public static void main(String[] args) {
		int n = 123;
		int rev = 0;
		int sum = 0;

		while (n > 0) {
		    int digit = n % 10;
		    sum = sum + digit;
		    n = n / 10;
		}
		System.out.println("sum :: " +sum);
		
		System.out.println(10/3);

		while (n > 0) {
			int digit = n % 10;
			System.out.println("n = " + n + " digit " + digit);
			rev = rev * 10 + digit;
			System.out.println("rev :: " + rev);

			n = n / 10;
		}
		
		System.out.println("Reverse = " +rev);
		
		System.out.println(n%10);
		
		
		
		String str = "123";
		
	}

}
