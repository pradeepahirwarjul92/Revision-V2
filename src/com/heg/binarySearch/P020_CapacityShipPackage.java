package com.heg.binarySearch;

public class P020_CapacityShipPackage {

	public static int shipWithinDays(int[] weights, int days) {

        int low = 0;
        int high = 0;

        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canShip(weights, days, mid)) {

                ans = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return ans;
    }

    public static boolean canShip(int[] weights, int days, int capacity) {

        int count = 1;
        int sum = 0;

        for (int weight : weights) {

            if (sum + weight <= capacity) {

                sum += weight;

            } else {

                count++;
                sum = weight;
            }

            if (count > days) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        int days = 5;

        System.out.println(shipWithinDays(weights, days));
    }
}
