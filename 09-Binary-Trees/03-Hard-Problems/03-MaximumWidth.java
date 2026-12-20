/**
 * Problem: Find the maximum width across all levels of a binary tree (counting null gaps)
 * Difficulty: Medium
 * Pattern: BFS with Normalized Heap Indexing
 * Approach: Assign each node 0-based index shifted by level's leftmost index to prevent integer overflow.
 * TC: O(N)
 * SC: O(W)
 */

import java.util.LinkedList;
import java.util.Queue;

class MaximumWidth {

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

    static class Pair {
        Node node;
        int idx;
        Pair(Node node, int idx) { this.node = node; this.idx = idx; }
    }

    // Optimal BFS shifting indices relative to each level's start
    static int maxWidth(Node root) {
        if (root == null) return 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        int best = 0;
        while (!q.isEmpty()) {
            int sz = q.size();
            int base = q.peek().idx;
            int first = 0, last = 0;
            for (int i = 0; i < sz; i++) {
                Pair p = q.poll();
                int cur = p.idx - base;
                if (i == 0) first = cur;
                if (i == sz - 1) last = cur;
                if (p.node.left != null) q.offer(new Pair(p.node.left, 2 * cur + 1));
                if (p.node.right != null) q.offer(new Pair(p.node.right, 2 * cur + 2));
            }
            best = Math.max(best, last - first + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        Node t = new Node(1, new Node(3, new Node(5), new Node(3)), new Node(2, null, new Node(9)));
        System.out.println(maxWidth(t));
        System.out.println(maxWidth(sampleTree()));
        System.out.println(maxWidth(null));
    }
}
