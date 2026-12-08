package com.heg.linkedlist;

public class P005_ReorderLinkedList {
	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static void reorderList(Node head) {

	        if (head == null || head.next == null) {
	            return;
	        }

	        // Step 1: Find middle
	        Node slow = head;
	        Node fast = head;

	        while (fast.next != null && fast.next.next != null) {
	            slow = slow.next;
	            fast = fast.next.next;
	        }

	        // Step 2: Reverse second half
	        Node second = slow.next;
	        slow.next = null;

	        Node prev = null;

	        while (second != null) {

	            Node next = second.next;

	            second.next = prev;

	            prev = second;
	            second = next;
	        }

	        // Step 3: Merge two halves
	        Node first = head;
	        second = prev;

	        while (second != null) {

	            Node firstNext = first.next;
	            Node secondNext = second.next;

	            first.next = second;
	            second.next = firstNext;

	            first = firstNext;
	            second = secondNext;
	        }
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

	        reorderList(head);

	        System.out.println("Reordered List:");
	        printList(head);
	    }
}
