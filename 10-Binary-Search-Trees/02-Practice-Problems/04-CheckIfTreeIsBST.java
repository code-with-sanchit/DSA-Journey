/**
 * Problem: Validate whether a binary tree satisfies BST ordering
 * Difficulty: Medium
 * Pattern: Range Bounds DFS
 * Approach: Pass strict (min, max) long bounds down every recursive call.
 * TC: O(N)
 * SC: O(H)
 */

class CheckIfTreeIsBST {

    static class Node {
        int val;
        Node left, right;
        Node(int val) { this.val = val; }
        Node(int val, Node left, Node right) { this.val = val; this.left = left; this.right = right; }
    }

    static Node sampleBST() {
        return new Node(8,
                new Node(4, new Node(2), new Node(6)),
                new Node(12, new Node(10), new Node(14)));
    }

    // Optimal range check using long bounds to avoid int min/max collisions
    static boolean check(Node r, long min, long max) {
        if (r == null) return true;
        if (r.val <= min || r.val >= max) return false;
        return check(r.left, min, r.val) && check(r.right, r.val, max);
    }

    static boolean isValidBST(Node root) {
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public static void main(String[] args) {
        System.out.println(isValidBST(sampleBST()));
        Node bad = new Node(5, new Node(1), new Node(4, new Node(3), new Node(6)));
        System.out.println(isValidBST(bad));
        System.out.println(isValidBST(null));
    }
}
