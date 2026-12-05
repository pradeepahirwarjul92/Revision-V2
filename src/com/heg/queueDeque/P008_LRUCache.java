package com.heg.queueDeque;

import java.util.HashMap;

class LRUCache {

    class Node {
        int key;
        int value;

        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private int capacity;

    private HashMap<Integer, Node> map;

    private Node head;
    private Node tail;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    // Remove a node from linked list
    private void removeNode(Node node) {

        Node before = node.prev;
        Node after = node.next;

        before.next = after;
        after.prev = before;
    }

    // Insert node immediately after head
    private void addToFront(Node node) {

        Node first = head.next;

        node.next = first;
        node.prev = head;

        head.next = node;
        first.prev = node;
    }

    // Move node to most recently used position
    private void moveToFront(Node node) {

        removeNode(node);
        addToFront(node);
    }

    // Get value by key
    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Mark as recently used
        moveToFront(node);

        return node.value;
    }

    // Insert or update key-value pair
    public void put(int key, int value) {

        if (capacity <= 0) {
            return;
        }

        // Key already exists
        if (map.containsKey(key)) {

            Node node = map.get(key);

            node.value = value;

            moveToFront(node);

            return;
        }

        // Cache is full
        if (map.size() == capacity) {

            Node lru = tail.prev;

            removeNode(lru);

            map.remove(lru.key);
        }

        // Create new node
        Node newNode = new Node(key, value);

        addToFront(newNode);

        map.put(key, newNode);
    }
}

public class P008_LRUCache {

	public static void main(String[] args) {

        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        System.out.println(cache.get(1));

        cache.put(3, 30);

        System.out.println(cache.get(2));

        cache.put(4, 40);

        System.out.println(cache.get(1));
        System.out.println(cache.get(3));
        System.out.println(cache.get(4));
    }
}
