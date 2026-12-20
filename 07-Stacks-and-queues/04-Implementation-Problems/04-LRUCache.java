/**
 * Problem: Design an LRU Cache supporting get and put in O(1) average time
 * Difficulty: Hard
 * Pattern: HashMap + Doubly Linked List
 * Approach: Maintain most-recent node after head and least-recent before tail; move accessed nodes to front.
 * TC: O(1) for get and put
 * SC: O(capacity)
 */

import java.util.HashMap;
import java.util.Map;

class LRUCache {

    static class Node {
        int key, val;
        Node prev, next;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    private final int cap;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(-1, -1);
    private final Node tail = new Node(-1, -1);

    LRUCache(int capacity) {
        this.cap = Math.max(0, capacity);
        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // Optimal: O(1) lookup via map and O(1) recency update via DLL
    int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        remove(node);
        insertFront(node);
        return node.val;
    }

    void put(int key, int val) {
        if (cap == 0) return;
        if (map.containsKey(key)) {
            Node existing = map.get(key);
            existing.val = val;
            remove(existing);
            insertFront(existing);
            return;
        }
        if (map.size() == cap) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
        Node node = new Node(key, val);
        insertFront(node);
        map.put(key, node);
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));
        cache.put(3, 3);
        System.out.println(cache.get(2));
        System.out.println(cache.get(3));
    }
}
