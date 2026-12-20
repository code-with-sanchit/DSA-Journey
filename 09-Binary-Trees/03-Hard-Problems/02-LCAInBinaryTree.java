/**
 * Problem: Find the lowest common ancestor of two node values in a binary tree
 * Difficulty: Medium
 * Pattern: Bottom-Up DFS
 * Approach: Compare root-to-node paths as brute, or return node when both sides find a target in one DFS.
 * TC: O(N)
 * SC: O(H)
 */

import java.util.ArrayList;
import java.util.List;

class LCAInBinaryTree {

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

    // Brute: compute paths from root to p and q, return last shared node
    static boolean getPath(Node r, int target, List<Node> path) {
        if (r == null) return false;
        path.add(r);
        if (r.val == target) return true;
        if (getPath(r.left, target, path) || getPath(r.right, target, path)) return true;
        path.remove(path.size() - 1);
        return false;
    }

    static Node lcaBrute(Node root, int p, int q) {
        List<Node> p1 = new ArrayList<>(), p2 = new ArrayList<>();
        if (!getPath(root, p, p1) || !getPath(root, q, p2)) return null;
        int i = 0;
        while (i < p1.size() && i < p2.size() && p1.get(i) == p2.get(i)) i++;
        return p1.get(i - 1);
    }

    // Optimal: single DFS returns p/q upward and split point as LCA
    static Node lcaOptimal(Node root, int p, int q) {
        if (root == null || root.val == p || root.val == q) return root;
        Node left = lcaOptimal(root.left, p, q);
        Node right = lcaOptimal(root.right, p, q);
        if (left != null && right != null) return root;
        return (left != null) ? left : right;
    }

    public static void main(String[] args) {
        Node root = sampleTree();
        System.out.println(lcaBrute(root, 4, 5).val);
        System.out.println(lcaOptimal(root, 4, 7).val);
        System.out.println(lcaOptimal(root, 2, 5).val);
    }
}
