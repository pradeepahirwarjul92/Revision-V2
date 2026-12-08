package com.heg.linkedlist;
/*
Approach: Floyd's Cycle Detection Algorithm
1. Find the meeting point using slow and fast pointers.
2. Move one pointer to the head.
3. Move both pointers one step at a time to find the cycle starting node.
4. Traverse the cycle to find its last node.
5. Set its next to null.
*/
public class P006_RemoveLoopLinkedList {
	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static void removeLoop(Node head) {

	        if (head == null || head.next == null) {
	            return;
	        }

	        Node slow = head;
	        Node fast = head;

	        // Step 1: Detect cycle
	        boolean loopExists = false;

	        while (fast != null && fast.next != null) {

	            slow = slow.next;
	            fast = fast.next.next;

	            if (slow == fast) {
	                loopExists = true;
	                break;
	            }
	        }

	        if (!loopExists) {
	            return;
	        }

	        // Step 2: Find loop starting point
	        slow = head;

	        // Special case: loop starts at head
	        if (slow == fast) {

	            while (fast.next != slow) {
	                fast = fast.next;
	            }

	            fast.next = null;
	            return;
	        }

	        while (slow.next != fast.next) {
	            slow = slow.next;
	            fast = fast.next;
	        }

	        // Step 3: Remove loop
	        fast.next = null;
	    }

	    static void printList(Node head) {

	        Node temp = head;

	        while (temp != null) {
	            System.out.print(temp.data + " -> ");
	            temp = temp.next;
	        }

	        System.out.println("null");
	    }

	    public static void main(String[] args) {

	        Node head = new Node(1);
	        head.next = new Node(2);
	        head.next.next = new Node(3);
	        head.next.next.next = new Node(4);
	        head.next.next.next.next = new Node(5);

	        // Create loop: 5 -> 3
	        head.next.next.next.next.next = head.next.next;

	        removeLoop(head);

	        System.out.println("After removing loop:");
	        printList(head);
	    }
}
