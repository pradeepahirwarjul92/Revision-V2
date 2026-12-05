package com.heg.binarySearch;

public class P018_KokoEatingBananaProblem {

	public static int minEatingSpeed(int[] piles, int h) {

		int minSpeed = 1;
		int maxSpeed = 0;

		// Find maximum pile (maximum possible eating speed)
		for (int i = 0; i < piles.length; i++) {
			maxSpeed = Math.max(maxSpeed, piles[i]);
		}

		int answer = maxSpeed;

		System.out.println("Maximum pile: " + maxSpeed);
		System.out.println("Available hours: " + h);
		System.out.println("--------------------------------");

		while (minSpeed <= maxSpeed) {

			int eatingSpeed = minSpeed + (maxSpeed - minSpeed) / 2;
			long totalHours = 0;

			System.out.println("\nTrying eating speed: " + eatingSpeed);

			// Calculate total hours required
			for (int i = 0; i < piles.length; i++) {

				long numerator = piles[i] + (long) eatingSpeed - 1;

				long hoursForPile = numerator / eatingSpeed;

				System.out.println("Pile bananas       : " + piles[i]);
				System.out.println();
				System.out.println("Eating speed       : " + eatingSpeed);
				System.out.println("Numerator          : " + piles[i] + " + " + eatingSpeed + " - 1");
				System.out.println("Numerator result   : " + numerator);
				System.out.println("Division           : " + numerator + " / " + eatingSpeed);
				System.out.println("Hours required     : " + hoursForPile);
				System.out.println("--------------------------------");

				totalHours += hoursForPile;

				System.out.println("Pile: " + piles[i] + " | Hours required: " + hoursForPile);
			}

			System.out.println("Total hours required: " + totalHours);

			if (totalHours <= h) {

				answer = eatingSpeed;
				maxSpeed = eatingSpeed - 1;

				System.out.println("Possible! Koko can finish within " + h + " hours.");
				System.out.println("Update answer = " + answer);
				System.out.println("Search for smaller speed.");

			} else {

				minSpeed = eatingSpeed + 1;

				System.out.println("Not possible! Koko needs more speed.");
				System.out.println("Increase minimum speed.");
			}

			System.out.println("Updated search range: " + minSpeed + " to " + maxSpeed);
		}
		System.out.println("\nMinimum eating speed: " + answer);

		return answer;

	}

	public static void main(String[] args) {
		int piles[] = { 3, 6, 7, 11 };
		int h = 8;

		System.out.println(minEatingSpeed(piles, h));
	}

}
