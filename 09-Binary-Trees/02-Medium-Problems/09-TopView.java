/**
 * Problem: Return top view of a binary tree from leftmost column to rightmost column
 * Difficulty: Medium
 * Pattern: BFS + Horizontal Distance Map
 * Approach: Track (node, col) in BFS and keep only the first node seen per horizontal column.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeMap;

class TopView {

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

    static class State {
        Node node;
        int col;
        State(Node node, int col) { this.node = node; this.col = col; }
    }

    // Optimal BFS: first node encountered at each horizontal column is visible from top
    static List<Integer> topView(Node root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        Queue<State> q = new LinkedList<>();
        q.offer(new State(root, 0));
        while (!q.isEmpty()) {
            State s = q.poll();
            map.putIfAbsent(s.col, s.node.val);
            if (s.node.left != null) q.offer(new State(s.node.left, s.col - 1));
            if (s.node.right != null) q.offer(new State(s.node.right, s.col + 1));
        }
        res.addAll(map.values());
        return res;
    }

    public static void main(String[] args) {
        System.out.println(topView(sampleTree()));
        System.out.println(topView(new Node(1, new Node(2, null, new Node(4)), new Node(3))));
        System.out.println(topView(null));
    }
}
