package com.java.Linked;

/*
 * Operation: Add Node at Head in a Singly Linked List
 * Approach:
 * 1. Create a new node with the given value.
 * 2. Make the new node point to the current head.
 * 3. Update head to point to the new node.
 * 4. Display the updated linked list.
 *
 * Insertion Time Complexity: O(1)
 * Auxiliary Space Complexity: O(1)
 */
class ListNode {
	int val;
	ListNode next;

	public ListNode(int val) {
		this.val = val;
		this.next = null;
	}
}

class LinkedList {
	ListNode head;

	public void AddAtHead(int val) {
		ListNode temp = new ListNode(val);
		temp.next = head;
		head = temp;
		display();

	}

	public void display() {
		ListNode current = head;
		while (current != null) {
			System.out.print(current.val + " " + "->" + " ");
			current = current.next;

		}
		System.out.println("null");

	}
}

public class AddAtHead {

	public static void main(String[] args) {

		LinkedList list = new LinkedList();

		ListNode first = new ListNode(10);
		ListNode second = new ListNode(20);
		ListNode third = new ListNode(30);
		ListNode fourth = new ListNode(40);

		list.head = first;
		first.next = second;
		second.next = third;
		third.next = fourth;

		list.AddAtHead(5);
	}

}
