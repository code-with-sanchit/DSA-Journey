/**
 * Problem: Check if a binary tree is height-balanced (|leftH - rightH| <= 1 at every node)
 * Difficulty: Easy
 * Pattern: Bottom-Up DFS Early Exit
 * Approach: Recompute heights at each node as brute, or return -1 sentinel on imbalance in a single pass.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(H)
 */

class CheckBalancedBinaryTree {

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

    // Brute: compute left and right heights separately at every node
    static int height(Node r) {
        if (r == null) return 0;
        return 1 + Math.max(height(r.left), height(r.right));
    }

    static boolean isBalancedBrute(Node r) {
        if (r == null) return true;
        int lh = height(r.left), rh = height(r.right);
        return Math.abs(lh - rh) <= 1 && isBalancedBrute(r.left) && isBalancedBrute(r.right);
    }

    // Optimal: return -1 as soon as any subtree is unbalanced
    static int checkHeight(Node r) {
        if (r == null) return 0;
        int lh = checkHeight(r.left);
        if (lh == -1) return -1;
        int rh = checkHeight(r.right);
        if (rh == -1 || Math.abs(lh - rh) > 1) return -1;
        return 1 + Math.max(lh, rh);
    }

    static boolean isBalancedOptimal(Node r) {
        return checkHeight(r) != -1;
    }

    public static void main(String[] args) {
        System.out.println(isBalancedBrute(sampleTree()));
        Node skewed = new Node(1, new Node(2, new Node(3), null), null);
        System.out.println(isBalancedOptimal(skewed));
        System.out.println(isBalancedOptimal(null));
    }
}
