/**
 * Problem: Construct a BST from its preorder traversal array
 * Difficulty: Medium
 * Pattern: Upper-Bound Guided Recursion
 * Approach: Insert elements one by one as brute, or consume preorder array in O(N) using upper bound parameter.
 * TC: O(N * H) brute, O(N) optimal
 * SC: O(H)
 */

class ConstructBSTFromPreorder {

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

    // Brute: insert each preorder value from root
    static Node insert(Node r, int v) {
        if (r == null) return new Node(v);
        if (v < r.val) r.left = insert(r.left, v);
        else r.right = insert(r.right, v);
        return r;
    }

    static Node buildBrute(int[] pre) {
        if (pre == null || pre.length == 0) return null;
        Node root = null;
        for (int v : pre) root = insert(root, v);
        return root;
    }

    // Optimal: O(N) construction using upper bound and shared index
    static Node buildRec(int[] pre, int[] idx, int bound) {
        if (idx[0] >= pre.length || pre[idx[0]] > bound) return null;
        Node root = new Node(pre[idx[0]++]);
        root.left = buildRec(pre, idx, root.val);
        root.right = buildRec(pre, idx, bound);
        return root;
    }

    static Node buildOptimal(int[] pre) {
        if (pre == null || pre.length == 0) return null;
        return buildRec(pre, new int[]{0}, Integer.MAX_VALUE);
    }

    public static void main(String[] args) {
        int[] pre = {8, 5, 1, 7, 10, 12};
        Node r1 = buildBrute(pre);
        Node r2 = buildOptimal(pre);
        System.out.println(r1.val + " " + r1.left.right.val);
        System.out.println(r2.val + " " + r2.right.right.val);
        System.out.println(buildOptimal(new int[0]));
    }
}
