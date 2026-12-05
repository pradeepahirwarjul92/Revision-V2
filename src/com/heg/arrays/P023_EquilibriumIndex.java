package com.heg.arrays;

public class P023_EquilibriumIndex {
	public static int equilibriumIndex(int[] arr) {

        int totalSum = 0;
        int leftSum = 0;

        // Calculate total sum
        for (int num : arr) {
            totalSum += num;
        }

        // Find equilibrium index
        for (int i = 0; i < arr.length; i++) {

            // Right sum = Total - Left - Current
            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                return i;
            }

            // Update left sum
            leftSum += arr[i];
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 2, 2};

        int result = equilibriumIndex(arr);

        System.out.println("Equilibrium Index: " + result);
    }
}
