package com.heg.queueDeque;

import java.util.HashMap;

import com.heg.queueDeque.LFUCache.DoublyLinkedList;

class LFUCache {

    // Node of doubly linked list
    class Node {
        int key;
        int value;
        int freq;

        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    // Doubly linked list for each frequency
    class DoublyLinkedList {

        Node head;
        Node tail;
        int size;

        DoublyLinkedList() {

            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;

            size = 0;
        }

        // Add node at front (MRU)
        void addFirst(Node node) {

            Node first = head.next;

            node.next = first;
            node.prev = head;

            head.next = node;
            first.prev = node;

            size++;
        }

        // Remove a node
        void remove(Node node) {

            node.prev.next = node.next;
            node.next.prev = node.prev;

            node.prev = null;
            node.next = null;

            size--;
        }

        // Remove least recently used node
        Node removeLast() {

            if (size == 0) {
                return null;
            }

            Node node = tail.prev;

            remove(node);

            return node;
        }

        boolean isEmpty() {
            return size == 0;
        }
    }

    private int capacity;
    private int minFreq;

    // Key -> Node
    private HashMap<Integer, Node> keyToNode;

    // Frequency -> Doubly Linked List
    private HashMap<Integer, DoublyLinkedList> freqToList;

    public LFUCache(int capacity) {

        this.capacity = capacity;
        this.minFreq = 0;

        keyToNode = new HashMap<>();
        freqToList = new HashMap<>();
    }

    // Get value
    public int get(int key) {

        if (!keyToNode.containsKey(key)) {
            return -1;
        }

        Node node = keyToNode.get(key);

        // Increase frequency
        updateFrequency(node);

        return node.value;
    }

    // Insert or update
    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }

        // Key already exists
        if (keyToNode.containsKey(key)) {

            Node node = keyToNode.get(key);

            node.value = value;

            updateFrequency(node);

            return;
        }

        // Cache is full
        if (keyToNode.size() == capacity) {

            DoublyLinkedList minList =
                freqToList.get(minFreq);

            // Remove LRU node from minimum frequency
            Node lruNode = minList.removeLast();

            keyToNode.remove(lruNode.key);
        }

        // Insert new node with frequency 1
        Node newNode = new Node(key, value);

        keyToNode.put(key, newNode);

        freqToList
            .computeIfAbsent(
                1,
                f -> new DoublyLinkedList()
            )
            .addFirst(newNode);

        minFreq = 1;
    }

    // Increase node frequency
    private void updateFrequency(Node node) {

        int oldFreq = node.freq;

        DoublyLinkedList oldList =
            freqToList.get(oldFreq);

        // Remove from old frequency list
        oldList.remove(node);

        // Update minimum frequency if needed
        if (oldFreq == minFreq && oldList.isEmpty()) {
            minFreq++;
        }

        // Increase frequency
        node.freq++;

        // Add to new frequency list
        freqToList
            .computeIfAbsent(
                node.freq,
                f -> new DoublyLinkedList()
            )
            .addFirst(node);
    }
}

public class P009_LFUCache {

	public static void main(String[] args) {

        LFUCache cache = new LFUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1));

        cache.put(3, 30);

        System.out.println(cache.get(2));
        System.out.println(cache.get(3));

        cache.put(4, 40);

        System.out.println(cache.get(1));
        System.out.println(cache.get(3));
        System.out.println(cache.get(4));
    }
}
