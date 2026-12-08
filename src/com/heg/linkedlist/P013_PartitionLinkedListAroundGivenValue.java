package com.heg.linkedlist;
/*
Approach: Two dummy LinkedLists
- One list stores nodes smaller than X.
- Another list stores nodes greater than or equal to X.
- Connect both lists at the end.
*/

public class P013_PartitionLinkedListAroundGivenValue {
	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }

	    static Node partition(Node head, int x) {

	        Node smallDummy = new Node(-1);
	        Node largeDummy = new Node(-1);

	        Node small = smallDummy;
	        Node large = largeDummy;

	        Node curr = head;

	        while (curr != null) {

	            Node next = curr.next;

	            // Detach current node
	            curr.next = null;

	            if (curr.data < x) {

	                small.next = curr;
	                small = small.next;

	            } else {

	                large.next = curr;
	                large = large.next;
	            }

	            curr = next;
	        }

	        // Connect both partitions
	        small.next = largeDummy.next;

	        return smallDummy.next;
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
	        head.next = new Node(4);
	        head.next.next = new Node(3);
	        head.next.next.next = new Node(2);
	        head.next.next.next.next = new Node(5);
	        head.next.next.next.next.next = new Node(2);

	        int x = 3;

	        System.out.println("Original List:");
	        printList(head);

	        head = partition(head, x);

	        System.out.println("After Partition:");
	        printList(head);
	    }
}
