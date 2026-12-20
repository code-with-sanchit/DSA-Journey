/**
 * Problem: Design an LFU Cache evicting least-frequently used key (ties broken by LRU) in O(1)
 * Difficulty: Hard
 * Pattern: Frequency-Bucketed Doubly Linked Lists
 * Approach: Map key->Node and frequency->DLL; track minFreq for O(1) eviction.
 * TC: O(1) for get and put
 * SC: O(capacity)
 */

import java.util.HashMap;
import java.util.Map;

class LFUCache {

    static class Node {
        int key, val, freq = 1;
        Node prev, next;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    static class DList {
        Node head = new Node(-1, -1);
        Node tail = new Node(-1, -1);
        int size = 0;

        DList() {
            head.next = tail;
            tail.prev = head;
        }

        void addFront(Node n) {
            n.next = head.next;
            n.prev = head;
            head.next.prev = n;
            head.next = n;
            size++;
        }

        void remove(Node n) {
            n.prev.next = n.next;
            n.next.prev = n.prev;
            size--;
        }

        Node removeLast() {
            if (size == 0) return null;
            Node last = tail.prev;
            remove(last);
            return last;
        }
    }

    private final int cap;
    private int minFreq = 0;
    private final Map<Integer, Node> nodes = new HashMap<>();
    private final Map<Integer, DList> buckets = new HashMap<>();

    LFUCache(int capacity) {
        this.cap = Math.max(0, capacity);
    }

    private void bump(Node n) {
        int oldFreq = n.freq;
        DList oldList = buckets.get(oldFreq);
        oldList.remove(n);
        if (oldFreq == minFreq && oldList.size == 0) minFreq++;
        n.freq++;
        buckets.computeIfAbsent(n.freq, k -> new DList()).addFront(n);
    }

    // Optimal: O(1) get and put using frequency buckets
    int get(int key) {
        Node n = nodes.get(key);
        if (n == null) return -1;
        bump(n);
        return n.val;
    }

    void put(int key, int val) {
        if (cap == 0) return;
        if (nodes.containsKey(key)) {
            Node n = nodes.get(key);
            n.val = val;
            bump(n);
            return;
        }
        if (nodes.size() == cap) {
            DList minList = buckets.get(minFreq);
            Node evicted = minList.removeLast();
            if (evicted != null) nodes.remove(evicted.key);
        }
        Node n = new Node(key, val);
        minFreq = 1;
        nodes.put(key, n);
        buckets.computeIfAbsent(1, k -> new DList()).addFront(n);
    }

    public static void main(String[] args) {
        LFUCache cache = new LFUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));
        cache.put(3, 3);
        System.out.println(cache.get(2));
        System.out.println(cache.get(3));
    }
}
