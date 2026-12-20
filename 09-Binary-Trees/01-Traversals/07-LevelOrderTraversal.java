/**
 * Problem: Return level-order traversal of a binary tree grouped by level
 * Difficulty: Medium
 * Pattern: BFS Queue
 * Approach: Process queue level by level using the snapshot size at each iteration.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class LevelOrderTraversal {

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

    // Optimal BFS grouping nodes per depth
    static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                Node cur = q.poll();
                level.add(cur.val);
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            res.add(level);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(levelOrder(sampleTree()));
        System.out.println(levelOrder(new Node(9)));
        System.out.println(levelOrder(null));
    }
}
