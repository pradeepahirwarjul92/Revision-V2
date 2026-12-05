package com.heg.queueDeque;

import java.util.ArrayList;
import java.util.NoSuchElementException;

class MyPriorityQueue {

    private ArrayList<Integer> heap;

    MyPriorityQueue() {
        heap = new ArrayList<>();
    }

    // Insert an element
    public void offer(int value) {

        heap.add(value);

        int index = heap.size() - 1;

        // Heapify Up
        while (index > 0) {

            int parent = (index - 1) / 2;

            if (heap.get(index) < heap.get(parent)) {

                swap(index, parent);

                index = parent;

            } else {
                break;
            }
        }
    }

    // Return minimum element
    public int peek() {

        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        return heap.get(0);
    }

    // Remove minimum element
    public int poll() {

        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

        int answer = heap.get(0);

        int last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, last);

            heapifyDown(0);
        }

        return answer;
    }

    // Heapify Down
    private void heapifyDown(int index) {

        int size = heap.size();

        while (true) {

            int smallest = index;

            int left = 2 * index + 1;
            int right = 2 * index + 2;

            if (left < size &&
                heap.get(left) < heap.get(smallest)) {

                smallest = left;
            }

            if (right < size &&
                heap.get(right) < heap.get(smallest)) {

                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            swap(index, smallest);

            index = smallest;
        }
    }

    // Swap two elements
    private void swap(int i, int j) {

        int temp = heap.get(i);

        heap.set(i, heap.get(j));

        heap.set(j, temp);
    }

    public int size() {
        return heap.size();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void display() {
        System.out.println(heap);
    }
}
public class P007_PriorityQueue {

	public static void main(String[] args) {

        MyPriorityQueue pq = new MyPriorityQueue();

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);
        pq.offer(5);

        System.out.print("Heap: ");
        pq.display();

        System.out.println("Peek: " + pq.peek());

        System.out.println("Removed: " + pq.poll());

        System.out.print("After poll: ");
        pq.display();

        System.out.println("Size: " + pq.size());

        System.out.println("Is Empty: " + pq.isEmpty());

        System.out.println("Removal order:");

        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }
    }
}
