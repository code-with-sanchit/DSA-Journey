/**
 * Problem: Find minimum and maximum values in a BST
 * Difficulty: Easy
 * Pattern: Leftmost / Rightmost Walk
 * Approach: Walk left pointers for min and right pointers for max; return -1 if empty.
 * TC: O(H)
 * SC: O(1)
 */

class FindMinAndMaxInBST {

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

    // Minimum sits at the leftmost node
    static int findMin(Node root) {
        if (root == null) return -1;
        Node cur = root;
        while (cur.left != null) cur = cur.left;
        return cur.val;
    }

    // Maximum sits at the rightmost node
    static int findMax(Node root) {
        if (root == null) return -1;
        Node cur = root;
        while (cur.right != null) cur = cur.right;
        return cur.val;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        System.out.println("min: " + findMin(r));
        System.out.println("max: " + findMax(r));
        System.out.println("empty: " + findMin(null));
    }
}
