package com.heg.queueDeque;

class MyDequeM1 {

    // Node class
    class Node {

        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    MyDequeM1() {
        front = null;
        rear = null;
        size = 0;
    }

    // Insert at front
    public void insertFront(int value) {

        Node newNode = new Node(value);

        if (isEmpty()) {

            front = rear = newNode;

        } else {

            newNode.next = front;
            front.prev = newNode;

            front = newNode;
        }

        size++;
    }

    // Insert at rear
    public void insertRear(int value) {

        Node newNode = new Node(value);

        if (isEmpty()) {

            front = rear = newNode;

        } else {

            rear.next = newNode;
            newNode.prev = rear;

            rear = newNode;
        }

        size++;
    }

    // Delete from front
    public int deleteFront() {

        if (isEmpty()) {
            System.out.println("Deque is empty");
            return -1;
        }

        int removed = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        } else {
            front.prev = null;
        }

        size--;

        return removed;
    }

    // Delete from rear
    public int deleteRear() {

        if (isEmpty()) {
            System.out.println("Deque is empty");
            return -1;
        }

        int removed = rear.data;

        rear = rear.prev;

        if (rear == null) {
            front = null;
        } else {
            rear.next = null;
        }

        size--;

        return removed;
    }

    // Get front element
    public int getFront() {

        if (isEmpty()) {
            return -1;
        }

        return front.data;
    }

    // Get rear element
    public int getRear() {

        if (isEmpty()) {
            return -1;
        }

        return rear.data;
    }

    // Check empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Get size
    public int size() {
        return size;
    }

    // Display deque
    public void display() {

        Node current = front;

        while (current != null) {

            System.out.print(current.data + " ");

            current = current.next;
        }

        System.out.println();
    }
}
public class P012_DequeImplementation {

	public static void main(String[] args) {

		MyDequeM1 dq = new MyDequeM1();

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        System.out.print("Deque: ");
        dq.display();

        dq.insertFront(5);

        System.out.print("After insertFront: ");
        dq.display();

        dq.insertRear(40);

        System.out.print("After insertRear: ");
        dq.display();

        System.out.println(
            "Deleted Front: " + dq.deleteFront()
        );

        System.out.println(
            "Deleted Rear: " + dq.deleteRear()
        );

        System.out.print("Final Deque: ");
        dq.display();

        System.out.println("Front: " + dq.getFront());
        System.out.println("Rear: " + dq.getRear());

        System.out.println("Size: " + dq.size());
    }
}
