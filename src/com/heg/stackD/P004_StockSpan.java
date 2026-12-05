package com.heg.stackD;

import java.util.Arrays;
import java.util.Stack;

public class P004_StockSpan {
	public static int[] stockSpan(int[] price) {

        int n = price.length;

        int[] span = new int[n];

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {

            // Remove previous smaller or equal prices
            while (!stack.isEmpty() &&
                   price[stack.peek()] <= price[i]) {

                stack.pop();
            }

            // Calculate span
            if (stack.isEmpty()) {
                span[i] = i + 1;
            } else {
                span[i] = i - stack.peek();
            }

            // Store current index
            stack.push(i);
        }

        return span;
    }

    public static void main(String[] args) {

        int[] price = {100, 80, 60, 70, 60, 75, 85};

        int[] result = stockSpan(price);

        System.out.println("Stock Span:");

        System.out.println(Arrays.toString(result));
    }
}
