package com.heg.arrays;

public class P033_MissingAndRepeatingNumber {
	public static int[] findTwoElement(int[] arr, int n) {

        long sum = 0;
        long sumSq = 0;

        long expectedSum = (long) n * (n + 1) / 2;

        long expectedSq = (long) n * (n + 1) * (2L * n + 1) / 6;

        for (int num : arr) {
            sum += num;
            sumSq += (long) num * num;
        }

        // x = repeating number
        // y = missing number

        long diff = sum - expectedSum;
        long sqDiff = sumSq - expectedSq;

        // x - y = diff
        // x + y = sqDiff / diff

        long sumXY = sqDiff / diff;

        long repeating = (diff + sumXY) / 2;
        long missing = repeating - diff;

        return new int[]{
            (int) repeating,
            (int) missing
        };
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 3};

        int n = arr.length;

        int[] result = findTwoElement(arr, n);

        System.out.println("Repeating Number: " + result[0]);
        System.out.println("Missing Number: " + result[1]);
    }
}
