package com.heg.queueDeque;

class MyQueueM2 {

    // Node class
    class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    // Constructor
    MyQueueM2() {
        front = null;
        rear = null;
        size = 0;
    }

    // Insert element
    public void enqueue(int value) {

        Node newNode = new Node(value);

        // If queue is empty
        if (rear == null) {

            front = newNode;
            rear = newNode;

        } else {

            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    // Remove element
    public int dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        int removed = front.data;

        front = front.next;

        // If queue becomes empty
        if (front == null) {
            rear = null;
        }

        size--;

        return removed;
    }

    // Get front element
    public int peek() {

        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }

        return front.data;
    }

    // Check empty
    public boolean isEmpty() {
        return front == null;
    }

    // Get size
    public int size() {
        return size;
    }

    // Display queue
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Node current = front;

        while (current != null) {

            System.out.print(current.data + " ");

            current = current.next;
        }

        System.out.println();
    }
}
public class P011_ImplementQueueUsingLinkedList {

	public static void main(String[] args) {

		MyQueueM2 q = new MyQueueM2();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.print("Queue: ");
        q.display();

        System.out.println("Front: " + q.peek());

        System.out.println("Removed: " + q.dequeue());

        System.out.print("After dequeue: ");
        q.display();

        System.out.println("Size: " + q.size());

        q.enqueue(40);

        System.out.print("After enqueue: ");
        q.display();
    }
}
