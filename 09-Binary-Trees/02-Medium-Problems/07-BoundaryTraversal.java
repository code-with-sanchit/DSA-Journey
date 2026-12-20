/**
 * Problem: Return anti-clockwise boundary traversal of a binary tree
 * Difficulty: Medium
 * Pattern: Multi-Phase Tree Walk
 * Approach: Collect root, left boundary (excluding leaves), all leaves left-to-right, and reversed right boundary.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class BoundaryTraversal {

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

    static boolean isLeaf(Node n) {
        return n != null && n.left == null && n.right == null;
    }

    static void addLeft(Node r, List<Integer> res) {
        Node cur = r.left;
        while (cur != null) {
            if (!isLeaf(cur)) res.add(cur.val);
            cur = (cur.left != null) ? cur.left : cur.right;
        }
    }

    static void addLeaves(Node r, List<Integer> res) {
        if (r == null) return;
        if (isLeaf(r)) {
            res.add(r.val);
            return;
        }
        addLeaves(r.left, res);
        addLeaves(r.right, res);
    }

    static void addRight(Node r, List<Integer> res) {
        List<Integer> tmp = new ArrayList<>();
        Node cur = r.right;
        while (cur != null) {
            if (!isLeaf(cur)) tmp.add(cur.val);
            cur = (cur.right != null) ? cur.right : cur.left;
        }
        Collections.reverse(tmp);
        res.addAll(tmp);
    }

    // Optimal: root + left boundary + leaves + reversed right boundary
    static List<Integer> boundary(Node root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;
        if (!isLeaf(root)) res.add(root.val);
        addLeft(root, res);
        addLeaves(root, res);
        addRight(root, res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(boundary(sampleTree()));
        System.out.println(boundary(new Node(1)));
        System.out.println(boundary(null));
    }
}
