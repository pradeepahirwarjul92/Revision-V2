package com.heg.binarySearch;

public class P019_MinimumDaysToMakeBouquets {

	
	public static int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canMake(bloomDay, m, k, mid)) {

                ans = mid;
                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return ans;
    }

    public static boolean canMake(int[] bloomDay, int m, int k, int day) {

        int count = 0;
        int bouquets = 0;

        for (int i = 0; i < bloomDay.length; i++) {

            if (bloomDay[i] <= day) {

                count++;

                if (count == k) {
                    bouquets++;
                    count = 0;
                }

            } else {

                count = 0;
            }

            if (bouquets >= m) {
                return true;
            }
        }

        return false;
    }
    
    
	 public static void main(String[] args) {

	        int[] bloomDay = {1, 10, 3, 10, 2};

	        int m = 3;
	        int k = 1;

	        System.out.println(minDays(bloomDay, m, k));
	    }
}
