package com.heg.linkedlist;

public class P001_ReverseLinkedListGroupsK {

	 static class Node {
	        int data;
	        Node next;

	        Node(int data) {
	            this.data = data;
	        }
	    }
	 
	  static void printList(Node head) {

	        Node temp = head;

	        while (temp != null) {
	            System.out.print(temp.data + " -> ");
	            temp = temp.next;
	        }

	        System.out.println("null");
	    }
	 
	  static Node reverseKGroup(Node head, int k) {

	        if (head == null || k <= 1) {
	            return head;
	        }

	        Node dummy = new Node(-1);
	        dummy.next = head;

	        Node groupPrev = dummy;

	        while (true) {

	            Node kth = groupPrev;

	            // Find kth node
	            for (int i = 0; i < k && kth != null; i++) {
	                kth = kth.next;
	            }

	            if (kth == null) {
	                break;
	            }

	            Node groupNext = kth.next;

	            // Reverse current group
	            Node prev = groupNext;
	            Node curr = groupPrev.next;

	            while (curr != groupNext) {

	                Node next = curr.next;

	                curr.next = prev;
	                prev = curr;
	                curr = next;
	            }

	            Node oldGroupHead = groupPrev.next;

	            groupPrev.next = kth;
	            groupPrev = oldGroupHead;
	        }

	        return dummy.next;
	    }

	  
	  
	 public static void main(String[] args) {
		
		 Node head = new Node(1);
	        head.next = new Node(2);
	        head.next.next = new Node(3);
	        head.next.next.next = new Node(4);
	        head.next.next.next.next = new Node(5);
	        head.next.next.next.next.next = new Node(6);
	        head.next.next.next.next.next.next = new Node(7);
	        head.next.next.next.next.next.next.next = new Node(8);
	        
	        System.out.println("Original LinkedList:");
	        printList(head);
	        
	        int k = 3;
	        
	        head = reverseKGroup(head, k);
	        
	        System.out.println("After reversing in groups of " + k + ":");
	        printList(head);
	}
}
