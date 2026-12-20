/**
 * Problem: Find the node count of the largest BST subtree inside a binary tree
 * Difficulty: Hard
 * Pattern: Bottom-Up Postorder Tuple
 * Approach: Return (minVal, maxVal, size) from each subtree; valid BST if left.max < val < right.min.
 * TC: O(N)
 * SC: O(H)
 */

class LargestBSTInBinaryTree {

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

    static class Info {
        int min, max, size;
        Info(int min, int max, int size) { this.min = min; this.max = max; this.size = size; }
    }

    // Optimal postorder bottom-up check in O(N)
    static Info solve(Node r) {
        if (r == null) return new Info(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        Info left = solve(r.left);
        Info right = solve(r.right);
        if (left.max < r.val && r.val < right.min) {
            return new Info(Math.min(r.val, left.min), Math.max(r.val, right.max), left.size + right.size + 1);
        }
        return new Info(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.size, right.size));
    }

    static int largestBSTSize(Node root) {
        return solve(root).size;
    }

    public static void main(String[] args) {
        Node t = new Node(10, new Node(5, new Node(1), new Node(8)), new Node(15, null, new Node(7)));
        System.out.println(largestBSTSize(t));
        System.out.println(largestBSTSize(sampleBST()));
        System.out.println(largestBSTSize(null));
    }
}
