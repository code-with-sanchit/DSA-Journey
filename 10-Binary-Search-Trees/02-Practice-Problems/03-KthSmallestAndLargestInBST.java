/**
 * Problem: Find the Kth smallest and Kth largest elements in a BST
 * Difficulty: Medium
 * Pattern: Early-Stopping Inorder DFS
 * Approach: Inorder visits ascending (for Kth smallest); reverse inorder visits descending (for Kth largest).
 * TC: O(H + K)
 * SC: O(H)
 */

class KthSmallestAndLargestInBST {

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

    // Kth smallest using ascending inorder stopping early
    static void inorder(Node r, int[] state, int k) {
        if (r == null || state[0] >= k) return;
        inorder(r.left, state, k);
        if (++state[0] == k) {
            state[1] = r.val;
            return;
        }
        inorder(r.right, state, k);
    }

    static int kthSmallest(Node root, int k) {
        if (root == null || k <= 0) return -1;
        int[] state = {0, -1};
        inorder(root, state, k);
        return state[1];
    }

    // Kth largest using reverse inorder (Right -> Root -> Left)
    static void revInorder(Node r, int[] state, int k) {
        if (r == null || state[0] >= k) return;
        revInorder(r.right, state, k);
        if (++state[0] == k) {
            state[1] = r.val;
            return;
        }
        revInorder(r.left, state, k);
    }

    static int kthLargest(Node root, int k) {
        if (root == null || k <= 0) return -1;
        int[] state = {0, -1};
        revInorder(root, state, k);
        return state[1];
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        System.out.println("2nd smallest: " + kthSmallest(r, 2));
        System.out.println("2nd largest: " + kthLargest(r, 2));
        System.out.println("out of range: " + kthSmallest(r, 99));
    }
}
