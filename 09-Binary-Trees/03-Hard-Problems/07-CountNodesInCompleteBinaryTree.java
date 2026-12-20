/**
 * Problem: Count total nodes in a complete binary tree faster than O(N)
 * Difficulty: Medium
 * Pattern: Left/Right Spine Height Shortcut
 * Approach: Full DFS as brute, or return (2^h - 1) whenever left spine height equals right spine height.
 * TC: O(N) brute, O((log N)^2) optimal
 * SC: O(log N)
 */

class CountNodesInCompleteBinaryTree {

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

    // Brute: traverse every node
    static int countBrute(Node r) {
        if (r == null) return 0;
        return 1 + countBrute(r.left) + countBrute(r.right);
    }
}
