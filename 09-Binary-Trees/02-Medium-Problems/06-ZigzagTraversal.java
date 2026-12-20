/**
 * Problem: Return zigzag (alternating left-to-right / right-to-left) level order traversal
 * Difficulty: Medium
 * Pattern: BFS Queue with Direction Toggle
 * Approach: Use BFS placing values into pre-sized level array forward or backward based on level parity.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class ZigzagTraversal {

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

    // Optimal: direct index placement avoids reversing odd levels
    static List<List<Integer>> zigzag(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        boolean leftToRight = true;
        while (!q.isEmpty()) {
            int sz = q.size();
            Integer[] row = new Integer[sz];
            for (int i = 0; i < sz; i++) {
                Node cur = q.poll();
                int idx = leftToRight ? i : (sz - 1 - i);
                row[idx] = cur.val;
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            res.add(Arrays.asList(row));
            leftToRight = !leftToRight;
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(zigzag(sampleTree()));
        System.out.println(zigzag(new Node(1)));
        System.out.println(zigzag(null));
    }
}
