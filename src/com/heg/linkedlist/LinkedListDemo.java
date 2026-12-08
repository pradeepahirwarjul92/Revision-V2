
package com.heg.linkedlist;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListDemo {

    static Node insertAtBeginning(Node head, int value) {
        Node newNode = new Node(value);

        newNode.next = head;
        head = newNode;

        return head;
    }

    static Node insertAtEnd(Node head, int value) {
        Node newNode = new Node(value);
        
        if(head == null) {
        	return newNode;
        }
        
        Node temp = head;
        
        while(temp.next != null) {
        	temp = temp.next;
        }

        temp.next = newNode;
      
        return head;
    }

    
    static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
    
    static Node deleteFirst(Node head) {
        if (head == null) {
            return null;
        }

        head = head.next;
        return head;
    }
    
    static Node deleteLast(Node head) {
        if (head == null || head.next == null) {
            return null;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;

        return head;
    }
    
    
    static int findLength(Node head) {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }
    
    static boolean search(Node head, int target) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == target) {
                return true;
            }

            temp = temp.next;
        }

        return false;
    }
    
    
    static int findPosition(Node head, int target) {
        Node temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data == target) {
                return index;
            }

            temp = temp.next;
            index++;
        }

        return -1;
    }
    
    static Node findMiddle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
    
    
    
    static Node deleteAtPosition(Node head, int position) {

        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            return head.next;
        }

        Node temp = head;

        for (int i = 0; i < position - 1; i++) {
            if (temp.next == null) {
                return head;
            }
            temp = temp.next;
        }

        if (temp.next == null) {
            return head;
        }

        temp.next = temp.next.next;

        return head;
    }  
    
    
    static Node reverseList(Node head) {
    	
    	Node curr = head;
    	Node prev = null;
    	
    	
    	while(curr != null) {
    		
    		Node next = curr.next;
    		
    		curr.next = prev;
    		prev= curr;
    		curr=next;
    		
    	}
    	return prev;
    	
    }
    
    static Node reverseRecursive(Node head) {

        if (head == null || head.next == null) {
            return head;
        }

        Node newHead = reverseRecursive(head.next);

        head.next.next = head;
        head.next = null;

        return newHead;
    }
    
    
    static boolean hasCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
    
    static Node detectCycleStart(Node head) {

        Node slow = head;
        Node fast = head;

        // Step 1: Find meeting point
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                break;
            }
        }

        // No cycle
        if (fast == null || fast.next == null) {
            return null;
        }

        // Step 2: Find cycle starting node
        slow = head;

        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        return slow;
    }
    
    
    static Node nthFromEnd(Node head, int n) {

        if (n <= 0) return null;

        Node slow = head;
        Node fast = head;

        // Move fast n steps ahead
        for (int i = 0; i < n; i++) {
            if (fast == null) return null;
            fast = fast.next;
        }

        // Move both pointers
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        return slow;
    }
    
    
    static Node removeNthFromEnd(Node head, int n) {

        if (n <= 0) return head;

        Node dummy = new Node(0);
        dummy.next = head;

        Node slow = dummy;
        Node fast = dummy;

        // Move fast n steps ahead
        for (int i = 0; i < n; i++) {
            if (fast.next == null) return head;
            fast = fast.next;
        }

        // Move both pointers
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Delete the target node
        slow.next = slow.next.next;

        return dummy.next;
    }
    
    
    static Node getIntersection(Node headA, Node headB) {

        Node a = headA;
        Node b = headB;

        while (a != b) {

            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }

        return a;
    }
    
    static int cycleLength(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {

                int count = 1;
                Node temp = slow.next;

                while (temp != slow) {
                    count++;
                    temp = temp.next;
                }

                return count;
            }
        }

        return 0;
    }
    
    static Node mergeTwoLists(Node list1, Node list2) {

        Node dummy = new Node(-1);
        Node tail = dummy;

        while (list1 != null && list2 != null) {

            if (list1.data <= list2.data) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }

            tail = tail.next;
        }

        if (list1 != null) {
            tail.next = list1;
        } else {
            tail.next = list2;
        }

        return dummy.next;
    }
    
    
    static Node getMiddle(Node head) {

        if (head == null) return null;

        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
    
    
    static Node mergeSort(Node head) {

        // Base case
        if (head == null || head.next == null) {
            return head;
        }

        // Find middle
        Node middle = getMiddle(head);

        // Split into two halves
        Node rightHead = middle.next;
        middle.next = null;

        // Sort both halves
        Node left = mergeSort(head);
        Node right = mergeSort(rightHead);

        // Merge sorted halves
        return mergeTwoLists(left, right);
    }
    
    
    static Node removeDuplicates(Node head) {

        Node temp = head;

        while (temp != null && temp.next != null) {

            if (temp.data == temp.next.data) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }

        return head;
    }
    
    public static void main(String[] args) {

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.next = third;

        Node head = first;

        printList(head);
        
        
        
        
    }
}
