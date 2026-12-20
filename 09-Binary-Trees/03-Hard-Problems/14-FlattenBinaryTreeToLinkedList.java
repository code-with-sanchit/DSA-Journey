/**
 * Problem: Flatten a binary tree in place into a right-skewed linked list following preorder
 * Difficulty: Medium
 * Pattern: Morris Rewiring / Reverse Postorder
 * Approach: Reverse postorder recursion as brute, or splice left subtree's rightmost node to cur.right in O(1) space.
 * TC: O(N)
 * SC: O(H) recursive, O(1) Morris optimal
 */

class FlattenBinaryTreeToLinkedList {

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

    // Brute (recursive): reverse postorder links prev right child
    static void flattenRecHelper(Node r, Node[] prev) {
        if (r == null) return;
        flattenRecHelper(r.right, prev);
        flattenRecHelper(r.left, prev);
        r.right = prev[0];
        r.left = null;
        prev[0] = r;
    }

    static void flattenRecursive(Node root) {
        flattenRecHelper(root, new Node[1]);
    }

    // Optimal: Morris-style in-place rewiring using O(1) extra space
    static void flattenOptimal(Node root) {
        Node cur = root;
        while (cur != null) {
            if (cur.left != null) {
                Node pred = cur.left;
                while (pred.right != null) pred = pred.right;
                pred.right = cur.right;
                cur.right = cur.left;
                cur.left = null;
            }
            cur = cur.right;
        }
    }

    public static void main(String[] args) {
        Node a = sampleTree();
        flattenRecursive(a);
        for (Node c = a; c != null; c = c.right) System.out.print(c.val + " ");
        System.out.println();

        Node b = sampleTree();
        flattenOptimal(b);
        for (Node c = b; c != null; c = c.right) System.out.print(c.val + " ");
        System.out.println();
    }
}
