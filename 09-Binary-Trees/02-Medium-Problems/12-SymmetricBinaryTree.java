/**
 * Problem: Check whether a binary tree is a mirror image of itself around its center
 * Difficulty: Easy
 * Pattern: Mirror DFS
 * Approach: Recursively compare left.left with right.right and left.right with right.left.
 * TC: O(N)
 * SC: O(H)
 */

class SymmetricBinaryTree {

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

    // Optimal: mirror recursion checking symmetric pairs
    static boolean isMirror(Node a, Node b) {
        if (a == null && b == null) return true;
        if (a == null || b == null || a.val != b.val) return false;
        return isMirror(a.left, b.right) && isMirror(a.right, b.left);
    }

    static boolean isSymmetric(Node root) {
        return root == null || isMirror(root.left, root.right);
    }

    public static void main(String[] args) {
        Node sym = new Node(1, new Node(2, new Node(3), new Node(4)), new Node(2, new Node(4), new Node(3)));
        System.out.println(isSymmetric(sym));
        System.out.println(isSymmetric(sampleTree()));
        System.out.println(isSymmetric(null));
    }
}
