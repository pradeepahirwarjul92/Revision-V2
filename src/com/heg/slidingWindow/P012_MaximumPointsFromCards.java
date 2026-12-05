package com.heg.slidingWindow;

public class P012_MaximumPointsFromCards {

	public static int maxScore(int[] cardPoints, int k) {
		int n = cardPoints.length;

		// Calculate total sum
		int totalSum = 0;

		for (int num : cardPoints) {
			totalSum += num;
		}

		// If all cards are selected

		if (k == n) {
			return totalSum;
		}

		// window size = cards not selected
		int windowSize = n - k;

		int windowSum = 0;

		// calculate first window sum
		for (int i = 0; i < windowSize; i++) {
			windowSum += cardPoints[i];
		}

		int minSum = windowSum;

		// sliding window

		for (int i = windowSize; i < n; i++) {

			windowSum += cardPoints[i];
			windowSum -= cardPoints[i - windowSize];

			minSum = Math.min(minSum, windowSum);

		}

		// Maximum points
		return totalSum - minSum;

	}

	public static void main(String[] args) {

		int[] cardPoints = { 1, 2, 3, 4, 5, 6, 1 };

		int k = 3;

		System.out.println("Maximum Points: " + maxScore(cardPoints, k));
	}

}
