package com.heg.linkedlist;

import java.util.HashSet;
import java.util.Stack;

class ListNode {
    int val;
    ListNode next;
	public Object random;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class RemoveELementWithValu {

	/*
	 * Example: Remove all nodes with value 6. Input: 1 → 6 → 2 → 6 → 3 Output: 1 →
	 * 2 → 3
	 */
	ListNode removeElements(ListNode head, int val) {
		ListNode dummy = new ListNode(0);
		dummy.next = head;

		ListNode curr = dummy;

		while (curr.next != null) {
			if (curr.next.val == val) {
				curr.next = curr.next.next;
			} else {
				curr = curr.next;
			}
		}

		return dummy.next;
	}

	/*  Approach: 1. Find the middle. 2. Reverse the second half. 3. Compare both halves. */

	boolean isPalindrome(ListNode head) {
		if (head == null || head.next == null) {
			return true;
		}

		ListNode slow = head;
		ListNode fast = head;

		while (fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		ListNode second = reverse(slow.next);
		ListNode first = head;

		while (second != null) {
			if (first.val != second.val) {
				return false;
			}

			first = first.next;
			second = second.next;
		}

		return true;
	}

	ListNode reverse(ListNode head) {
		ListNode prev = null;
		ListNode curr = head;

		while (curr != null) {
			ListNode next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}

		return prev;
	}

	// 4. Reordering a Linked List

	/*
	 * Three steps: 1. Find the middle. 2. Reverse the second half. 3. Merge the two
	 * halves alternately.
	 */

	void reorderList(ListNode head) {
		if (head == null || head.next == null) {
			return;
		}

		// Find middle
		ListNode slow = head;
		ListNode fast = head;

		while (fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		// Reverse second half
		ListNode second = reverse(slow.next);
		slow.next = null;

		// Merge alternately
		ListNode first = head;

		while (second != null) {
			ListNode t1 = first.next;
			ListNode t2 = second.next;

			first.next = second;
			second.next = t1;

			first = t1;
			second = t2;
		}
	}

	ListNode partition(ListNode head, int x) {
		ListNode smallDummy = new ListNode(0);
		ListNode largeDummy = new ListNode(0);

		ListNode small = smallDummy;
		ListNode large = largeDummy;

		while (head != null) {
			if (head.val < x) {
				small.next = head;
				small = small.next;
			} else {
				large.next = head;
				large = large.next;
			}

			head = head.next;
		}

		large.next = null;
		small.next = largeDummy.next;

		return smallDummy.next;
	}

	ListNode swapPairs(ListNode head) {
		ListNode dummy = new ListNode(0);
		dummy.next = head;

		ListNode prev = dummy;

		while (prev.next != null && prev.next.next != null) {
			ListNode first = prev.next;
			ListNode second = first.next;

			first.next = second.next;
			second.next = first;
			prev.next = second;

			prev = first;
		}

		return dummy.next;
	}

	ListNode rotateRight(ListNode head, int k) {
		if (head == null || head.next == null || k == 0) {
			return head;
		}

		int length = 1;
		ListNode tail = head;

		while (tail.next != null) {
			tail = tail.next;
			length++;
		}

		k = k % length;

		if (k == 0) {
			return head;
		}

		tail.next = head;

		int steps = length - k;
		ListNode newTail = tail;

		while (steps-- > 0) {
			newTail = newTail.next;
		}

		ListNode newHead = newTail.next;
		newTail.next = null;

		return newHead;
	}

	ListNode reverseKGroup(ListNode head, int k) {
		if (head == null || k <= 1) {
			return head;
		}

		ListNode curr = head;
		int count = 0;

		// Check whether k nodes exist
		while (curr != null && count < k) {
			curr = curr.next;
			count++;
		}

		if (count < k) {
			return head;
		}

		// Reverse first k nodes
		ListNode prev = null;
		curr = head;

		for (int i = 0; i < k; i++) {
			ListNode next = curr.next;
			curr.next = prev;
			prev = curr;
			curr = next;
		}

		// Connect remaining groups
		head.next = reverseKGroup(curr, k);

		return prev;
	}

	ListNode removeDuplicates(ListNode head) {
		HashSet<Integer> seen = new HashSet<>();

		ListNode curr = head;
		ListNode prev = null;

		while (curr != null) {
			if (seen.contains(curr.val)) {
				prev.next = curr.next;
			} else {
				seen.add(curr.val);
				prev = curr;
			}

			curr = curr.next;
		}

		return head;
	}

	ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		ListNode dummy = new ListNode(0);
		ListNode curr = dummy;

		int carry = 0;

		while (l1 != null || l2 != null || carry != 0) {
			int sum = carry;

			if (l1 != null) {
				sum += l1.val;
				l1 = l1.next;
			}

			if (l2 != null) {
				sum += l2.val;
				l2 = l2.next;
			}

			carry = sum / 10;

			curr.next = new ListNode(sum % 10);
			curr = curr.next;
		}

		return dummy.next;
	}

	ListNode reverseBetween(ListNode head, int left, int right) {
		if (head == null || left == right) {
			return head;
		}

		ListNode dummy = new ListNode(0);
		dummy.next = head;

		ListNode prev = dummy;

		// Reach the node before left
		for (int i = 1; i < left; i++) {
			prev = prev.next;
		}

		ListNode curr = prev.next;

		// Reverse nodes using head insertion
		for (int i = 0; i < right - left; i++) {
			ListNode next = curr.next;

			curr.next = next.next;
			next.next = prev.next;
			prev.next = next;
		}

		return dummy.next;
	}

	ListNode sort012(ListNode head) {
		ListNode zeroDummy = new ListNode(0);
		ListNode oneDummy = new ListNode(0);
		ListNode twoDummy = new ListNode(0);

		ListNode zero = zeroDummy;
		ListNode one = oneDummy;
		ListNode two = twoDummy;

		ListNode curr = head;

		while (curr != null) {
			ListNode next = curr.next;
			curr.next = null;

			if (curr.val == 0) {
				zero.next = curr;
				zero = zero.next;
			} else if (curr.val == 1) {
				one.next = curr;
				one = one.next;
			} else if (curr.val == 2) {
				two.next = curr;
				two = two.next;
			}

			curr = next;
		}

		zero.next = oneDummy.next != null ? oneDummy.next : twoDummy.next;

		one.next = twoDummy.next;

		return zeroDummy.next;
	}

	ListNode copyRandomList(ListNode head) {
		if (head == null) {
			return null;
		}

		// Step 1: Insert copied nodes
		ListNode curr = head;

		while (curr != null) {
			ListNode copy = new ListNode(curr.val);

			copy.next = curr.next;
			curr.next = copy;

			curr = copy.next;
		}

		// Step 2: Assign random pointers
		curr = head;

		while (curr != null) {
			if (curr.random != null) {
				curr.next.random = curr.random.next;
			}

			curr = curr.next.next;
		}

		// Step 3: Separate lists
		ListNode dummy = new ListNode(0);
		ListNode copyTail = dummy;

		curr = head;

		while (curr != null) {
			ListNode copy = curr.next;

			curr.next = copy.next;
			copyTail.next = copy;

			copyTail = copy;
			curr = curr.next;
		}

		return dummy.next;
	}

	class Node {
		int val;
		Node prev;
		Node next;
		Node child;
	}

	Node flatten(Node head) {
		if (head == null) {
			return null;
		}

		Stack<Node> stack = new Stack<>();
		Node curr = head;

		while (curr != null) {
			if (curr.child != null) {

				if (curr.next != null) {
					stack.push(curr.next);
				}

				curr.next = curr.child;
				curr.child.prev = curr;
				curr.child = null;
			}

			if (curr.next == null && !stack.isEmpty()) {
				Node next = stack.pop();

				curr.next = next;
				next.prev = curr;
			}

			curr = curr.next;
		}

		return head;
	}

	ListNode sortList(ListNode head) {
		if (head == null || head.next == null) {
			return head;
		}

		ListNode slow = head;
		ListNode fast = head;
		ListNode prev = null;

		while (fast != null && fast.next != null) {
			prev = slow;
			slow = slow.next;
			fast = fast.next.next;
		}

		prev.next = null;

		ListNode left = sortList(head);
		ListNode right = sortList(slow);

		return merge(left, right);
	}

	ListNode merge(ListNode a, ListNode b) {
		ListNode dummy = new ListNode(0);
		ListNode tail = dummy;

		while (a != null && b != null) {
			if (a.val <= b.val) {
				tail.next = a;
				a = a.next;
			} else {
				tail.next = b;
				b = b.next;
			}

			tail = tail.next;
		}

		tail.next = (a != null) ? a : b;

		return dummy.next;
	}
}
