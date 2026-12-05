package com.heg.HashMapHashset;

import java.util.HashSet;

public class P016_HappyNumbers {
	public static boolean isHappy(int n) {

		HashSet<Integer> set = new HashSet<>();

		while (n != 1 && !set.contains(n)) {

			// Store current number
			set.add(n);

			// Calculate sum of squares of digits
			n = sumOfSquares(n);
		}

		return n == 1;
	}

	public static int sumOfSquares(int n) {

		int sum = 0;

		while (n > 0) {

			int digit = n % 10;

			sum += digit * digit;

			n = n / 10;
		}

		return sum;
	}

	public static void main(String[] args) {

		int n = 19;

		System.out.println(isHappy(n));
	}
}
