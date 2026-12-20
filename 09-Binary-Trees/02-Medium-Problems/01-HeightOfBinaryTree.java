/**
 * Problem: Find the maximum depth (height) of a binary tree
 * Difficulty: Easy
 * Pattern: Tree DFS / BFS
 * Approach: Recursive 1 + max(left, right) or BFS counting levels.
 * TC: O(N)
 * SC: O(H) recursive, O(W) BFS
 */

import java.util.LinkedList;
import java.util.Queue;

class HeightOfBinaryTree {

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

    // Recursive DFS height
    static int heightRec(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(heightRec(root.left), heightRec(root.right));
    }

    // Iterative BFS counting total levels
    static int heightBFS(Node root) {
        if (root == null) return 0;
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        int depth = 0;
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                Node cur = q.poll();
                if (cur.left != null) q.offer(cur.left);
                if (cur.right != null) q.offer(cur.right);
            }
            depth++;
        }
        return depth;
    }

    public static void main(String[] args) {
        System.out.println(heightRec(sampleTree()));
        System.out.println(heightBFS(new Node(1, new Node(2, new Node(3), null), null)));
        System.out.println(heightBFS(null));
    }
}
