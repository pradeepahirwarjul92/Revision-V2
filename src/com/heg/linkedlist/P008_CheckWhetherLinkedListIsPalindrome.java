package com.heg.linkedlist;
/*
Optimized approach:
1. Find the middle.
2. Reverse the second half.
3. Compare both halves.
4. Restore the original list (good practice for production-quality code).

Complexity:
- Time: O(n)
- Space: O(1)
Interviewer follow-ups:
- Can you solve using Stack?
- Can you solve using recursion?
- What happens if the list has an even number of nodes?
- Why restore the original LinkedList?
*/	

public class P008_CheckWhetherLinkedListIsPalindrome {
	static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node reverse(Node head) {

        Node prev = null;
        Node curr = head;

        while (curr != null) {

            Node next = curr.next;

            curr.next = prev;

            prev = curr;
            curr = next;
        }

        return prev;
    }

    static boolean isPalindrome(Node head) {

        if (head == null || head.next == null) {
            return true;
        }

        // Find middle
        Node slow = head;
        Node fast = head;

        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Reverse second half
        Node secondHalf = reverse(slow.next);

        Node first = head;
        Node second = secondHalf;

        boolean result = true;

        // Compare both halves
        while (second != null) {

            if (first.data != second.data) {
                result = false;
                break;
            }

            first = first.next;
            second = second.next;
        }

        // Restore original LinkedList
        slow.next = reverse(secondHalf);

        return result;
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
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(1);

        System.out.println("Original List:");
        printList(head);

        if (isPalindrome(head)) {
            System.out.println("LinkedList is Palindrome");
        } else {
            System.out.println("LinkedList is NOT Palindrome");
        }

        System.out.println("After checking:");
        printList(head);
    }
}
