/**
 * Problem: Return both right side view and left side view of a binary tree
 * Difficulty: Medium
 * Pattern: DFS Depth First-Seen
 * Approach: Visit right-first for right view and left-first for left view, recording first node at each level.
 * TC: O(N)
 * SC: O(H)
 */

import java.util.ArrayList;
import java.util.List;

class RightAndLeftView {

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

    // Right view: visit right child before left child
    static void rightDfs(Node r, int depth, List<Integer> res) {
        if (r == null) return;
        if (depth == res.size()) res.add(r.val);
        rightDfs(r.right, depth + 1, res);
        rightDfs(r.left, depth + 1, res);
    }

    static List<Integer> rightView(Node root) {
        List<Integer> res = new ArrayList<>();
        rightDfs(root, 0, res);
        return res;
    }

    // Left view: visit left child before right child
    static void leftDfs(Node r, int depth, List<Integer> res) {
        if (r == null) return;
        if (depth == res.size()) res.add(r.val);
        leftDfs(r.left, depth + 1, res);
        leftDfs(r.right, depth + 1, res);
    }

    static List<Integer> leftView(Node root) {
        List<Integer> res = new ArrayList<>();
        leftDfs(root, 0, res);
        return res;
    }

    public static void main(String[] args) {
        Node t = new Node(1, new Node(2, null, new Node(5)), new Node(3, null, new Node(4)));
        System.out.println("right: " + rightView(t));
        System.out.println("left: " + leftView(t));
        System.out.println("empty: " + rightView(null));
    }
}
