/**
 * Problem: Find minimum time required to burn entire binary tree starting from target value
 * Difficulty: Hard
 * Pattern: Parent Map + Radial BFS
 * Approach: Map parents and locate target node, then simulate BFS wave measuring seconds until tree burns.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class MinimumTimeToBurnTree {

    static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
        Node(int val, Node left, Node right) { this.val = val; this.left = left; this.right = right; }
    }

    static Node sampleTree() {
        return new Node(1,
                new Node(2, new Node(4), new Node(5)),
                new Node(3, new Node(6), new Node(7)));
    }

    static Node mapParentsAndFind(Node root, int target, Map<Node, Node> parent) {
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        Node found = null;
        while (!q.isEmpty()) {
            Node cur = q.poll();
            if (cur.val == target) found = cur;
            if (cur.left != null) { parent.put(cur.left, cur); q.offer(cur.left); }
            if (cur.right != null) { parent.put(cur.right, cur); q.offer(cur.right); }
        }
        return found;
    }

    // Optimal BFS counting time layers until all nodes are burned
    static int minTimeToBurn(Node root, int target) {
        if (root == null) return 0;
        Map<Node, Node> parent = new HashMap<>();
        Node start = mapParentsAndFind(root, target, parent);
        if (start == null) return -1;
        Queue<Node> q = new LinkedList<>();
        Set<Node> vis = new HashSet<>();
        q.offer(start);
        vis.add(start);
        int time = 0;
        while (!q.isEmpty()) {
            int sz = q.size();
            boolean burnedAny = false;
            for (int i = 0; i < sz; i++) {
                Node cur = q.poll();
                if (cur.left != null && vis.add(cur.left)) { q.offer(cur.left); burnedAny = true; }
                if (cur.right != null && vis.add(cur.right)) { q.offer(cur.right); burnedAny = true; }
                Node p = parent.get(cur);
                if (p != null && vis.add(p)) { q.offer(p); burnedAny = true; }
            }
            if (burnedAny) time++;
        }
        return time;
    }

    public static void main(String[] args) {
        System.out.println(minTimeToBurn(sampleTree(), 4));
        System.out.println(minTimeToBurn(sampleTree(), 1));
        System.out.println(minTimeToBurn(sampleTree(), 99));
    }
}
