/**
 * Problem: Deep copy a linked list where each node has both next and random pointers
 * Difficulty: Hard
 * Pattern: Interleaving Nodes / HashMap
 * Approach: Map old node to copy in HashMap as brute, or interleave copies between originals in O(1) extra space.
 * TC: O(N)
 * SC: O(N) brute, O(1) extra optimal
 */

import java.util.HashMap;
import java.util.Map;

class CloneLinkedListWithRandomPointer {

    static class RNode {
        int val;
        RNode next;
        RNode random;
        RNode(int val) { this.val = val; }
    }

    static String describe(RNode head) {
        StringBuilder sb = new StringBuilder();
        for (RNode c = head; c != null; c = c.next) {
            sb.append(c.val).append("(r=").append(c.random == null ? "null" : c.random.val).append(") -> ");
        }
        return sb.append("null").toString();
    }

    // Brute: HashMap from original node to cloned node
    static RNode cloneMap(RNode head) {
        if (head == null) return null;
        Map<RNode, RNode> map = new HashMap<>();
        for (RNode c = head; c != null; c = c.next) map.put(c, new RNode(c.val));
        for (RNode c = head; c != null; c = c.next) {
            RNode copy = map.get(c);
            copy.next = map.get(c.next);
            copy.random = map.get(c.random);
        }
        return map.get(head);
    }

    // Optimal: insert copies inline, wire random links, then detach lists
    static RNode cloneOptimal(RNode head) {
        if (head == null) return null;
        for (RNode c = head; c != null; c = c.next.next) {
            RNode copy = new RNode(c.val);
            copy.next = c.next;
            c.next = copy;
        }
        for (RNode c = head; c != null; c = c.next.next) {
            if (c.random != null) {
                c.next.random = c.random.next;
            }
        }
        RNode dummy = new RNode(0), tail = dummy;
        for (RNode c = head; c != null; c = c.next) {
            RNode copy = c.next;
            c.next = copy.next;
            tail.next = copy;
            tail = copy;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        RNode a = new RNode(7), b = new RNode(13), c = new RNode(11);
        a.next = b; b.next = c;
        b.random = a; c.random = b;
        System.out.println("map: " + describe(cloneMap(a)));
        System.out.println("opt: " + describe(cloneOptimal(a)));
        System.out.println("orig: " + describe(a));
    }
}
