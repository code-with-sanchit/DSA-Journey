/**
 * Problem: Check whether two binary trees are structurally identical with same node values
 * Difficulty: Easy
 * Pattern: Synchronized DFS
 * Approach: Compare root values and recursively check left and right subtrees together.
 * TC: O(min(N, M))
 * SC: O(min(H1, H2))
 */

class CheckIdenticalTrees {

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

    // Optimal: synchronized recursive comparison
    static boolean isSame(Node a, Node b) {
        if (a == null && b == null) return true;
        if (a == null || b == null || a.val != b.val) return false;
        return isSame(a.left, b.left) && isSame(a.right, b.right);
    }

    public static void main(String[] args) {
        System.out.println(isSame(sampleTree(), sampleTree()));
        System.out.println(isSame(sampleTree(), new Node(1, new Node(3), new Node(2))));
        System.out.println(isSame(null, null));
    }
}
