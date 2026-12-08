package com.heg.linkedlist;


import java.util.*;

class LFUCache {

    private int capacity;
    private int minFreq;

    // key -> value
    private Map<Integer, Integer> keyToValue;

    // key -> frequency
    private Map<Integer, Integer> keyToFreq;

    // frequency -> keys (LRU order)
    private Map<Integer, LinkedHashSet<Integer>> freqToKeys;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;

        keyToValue = new HashMap<>();
        keyToFreq = new HashMap<>();
        freqToKeys = new HashMap<>();
    }

    // GET operation
    public int get(int key) {

        if (!keyToValue.containsKey(key)) {
            return -1;
        }

        // Increase frequency
        increaseFreq(key);

        return keyToValue.get(key);
    }

    // PUT operation
    public void put(int key, int value) {

        if (capacity == 0) {
            return;
        }

        // If key already exists
        if (keyToValue.containsKey(key)) {
            keyToValue.put(key, value);
            increaseFreq(key);
            return;
        }

        // Cache is full: evict LFU + LRU
        if (keyToValue.size() == capacity) {

            LinkedHashSet<Integer> keys =
                freqToKeys.get(minFreq);

            // Remove least recently used key
            int evictKey = keys.iterator().next();

            keys.remove(evictKey);

            if (keys.isEmpty()) {
                freqToKeys.remove(minFreq);
            }

            keyToValue.remove(evictKey);
            keyToFreq.remove(evictKey);
        }

        // Insert new key with frequency 1
        keyToValue.put(key, value);
        keyToFreq.put(key, 1);

        freqToKeys
            .computeIfAbsent(1, k -> new LinkedHashSet<>())
            .add(key);

        minFreq = 1;
    }

    // Increase frequency of a key
    private void increaseFreq(int key) {

        int freq = keyToFreq.get(key);

        LinkedHashSet<Integer> keys =
            freqToKeys.get(freq);

        keys.remove(key);

        // Remove empty frequency group
        if (keys.isEmpty()) {

            freqToKeys.remove(freq);

            if (minFreq == freq) {
                minFreq++;
            }
        }

        // Increase frequency
        int newFreq = freq + 1;

        keyToFreq.put(key, newFreq);

        freqToKeys
            .computeIfAbsent(
                newFreq,
                k -> new LinkedHashSet<>()
            )
            .add(key);
    }
    
    public static void main(String[] args) {
    	LFUCache cache = new LFUCache(2);

    	cache.put(1, 10);
    	cache.put(2, 20);

    	cache.get(1);      // returns 10

    	cache.put(3, 30);  // evicts key 2

    	cache.get(2);      // returns -1
    	cache.get(3);      // returns 30
    	cache.get(1);      // returns 10
	}
}
