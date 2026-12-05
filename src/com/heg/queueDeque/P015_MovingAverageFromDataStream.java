package com.heg.queueDeque;

import java.util.LinkedList;
import java.util.Queue;

class MovingAverage {

    private Queue<Integer> queue;
    private int size;
    private double sum;

    public MovingAverage(int size) {

        this.size = size;

        queue = new LinkedList<>();

        sum = 0;
    }

    public double next(int val) {

        // Add new element
        queue.offer(val);

        sum += val;

        // Remove oldest element if window is full
        if (queue.size() > size) {

            int removed = queue.poll();

            sum -= removed;
        }

        // Calculate moving average
        return sum / queue.size();
    }
}
public class P015_MovingAverageFromDataStream {

	 public static void main(String[] args) {

	        MovingAverage ma = new MovingAverage(3);

	        System.out.println(ma.next(1));

	        System.out.println(ma.next(10));

	        System.out.println(ma.next(3));

	        System.out.println(ma.next(5));
	    }
	
}
