package com.heg.linkedlist;
/*
Optimized approach:
1. Find the length of the LinkedList.
2. Calculate k % length.
3. Connect the last node to the head.
4. Find the new tail.
5. Break the circular connection.

*/
public class P011_RotateLinkedListKPositions {
	static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node rotateRight(Node head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        Node tail = head;
        int length = 1;

        // Find length and tail
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        // Make circular list
        tail.next = head;

        // Find new tail
        int steps = length - k;

        Node newTail = head;

        for (int i = 1; i < steps; i++) {
            newTail = newTail.next;
        }

        Node newHead = newTail.next;

        // Break circular connection
        newTail.next = null;

        return newHead;
    }

    static void printList(Node head) {

        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        System.out.println("Original List:");
        printList(head);

        int k = 2;

        head = rotateRight(head, k);

        System.out.println("After rotation:");
        printList(head);
    }
}
