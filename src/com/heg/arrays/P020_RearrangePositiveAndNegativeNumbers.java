package com.heg.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class P020_RearrangePositiveAndNegativeNumbers {
	public static int[] rearrange(int[] nums) {

        int n = nums.length;

        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();

        // Separate positive and negative numbers
        for (int num : nums) {
            if (num >= 0) {
                positive.add(num);
            } else {
                negative.add(num);
            }
        }

        int[] result = new int[n];

        int p = 0;
        int neg = 0;

        // Place positive and negative alternately
        for (int i = 0; i < n; i += 2) {
            result[i] = positive.get(p++);
            result[i + 1] = negative.get(neg++);
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, -3, -1, -2, 3};

        int[] result = rearrange(nums);

        System.out.println(Arrays.toString(result));
    }
}
