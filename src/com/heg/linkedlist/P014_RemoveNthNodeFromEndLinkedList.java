package com.heg.linkedlist;

/*
Optimized approach: Two pointers
1. Create a dummy node before the head.
2. Move the fast pointer N steps forward.
3. Move both pointers until fast reaches the last node.
4. Remove the node after slow.
*/
public class P014_RemoveNthNodeFromEndLinkedList {

	static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node removeNthFromEnd(Node head, int n) {

        Node dummy = new Node(-1);
        dummy.next = head;

        Node fast = dummy;
        Node slow = dummy;

        // Move fast pointer N steps
        for (int i = 0; i < n; i++) {

            if (fast.next == null) {
                throw new IllegalArgumentException(
                    "N is greater than list length"
                );
            }

            fast = fast.next;
        }

        // Move both pointers
        while (fast.next != null) {

            fast = fast.next;
            slow = slow.next;
        }

        // Remove Nth node from end
        slow.next = slow.next.next;

        return dummy.next;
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

        int n = 2;

        System.out.println("Original List:");
        printList(head);

        head = removeNthFromEnd(head, n);

        System.out.println("After removing " + n + "th node from end:");
        printList(head);
    }
}
