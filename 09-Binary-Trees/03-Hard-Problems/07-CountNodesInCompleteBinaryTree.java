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

    // Optimal: exploit full-subtree formula (1 << h) - 1
    static int leftHeight(Node r) {
        int h = 0;
        while (r != null) { h++; r = r.left; }
        return h;
    }

    static int rightHeight(Node r) {
        int h = 0;
        while (r != null) { h++; r = r.right; }
        return h;
    }

    static int countOptimal(Node r) {
        if (r == null) return 0;
        int lh = leftHeight(r);
        int rh = rightHeight(r);
        if (lh == rh) return (1 << lh) - 1;
        return 1 + countOptimal(r.left) + countOptimal(r.right);
    }

    public static void main(String[] args) {
        System.out.println(countBrute(sampleTree()));
        Node t = new Node(1, new Node(2, new Node(4), new Node(5)), new Node(3, new Node(6), null));
        System.out.println(countOptimal(t));
        System.out.println(countOptimal(null));
    }
}
