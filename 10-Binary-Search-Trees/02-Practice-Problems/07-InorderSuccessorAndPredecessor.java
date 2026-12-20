/**
 * Problem: Find inorder predecessor and successor of a key in a BST
 * Difficulty: Medium
 * Pattern: BST Guided Walk
 * Approach: Walk down BST updating predecessor when node < key and successor when node > key.
 * TC: O(H)
 * SC: O(1)
 */

class InorderSuccessorAndPredecessor {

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

    // Find smallest value strictly greater than key
    static int successor(Node root, int key) {
        int ans = -1;
        Node cur = root;
        while (cur != null) {
            if (cur.val > key) {
                ans = cur.val;
                cur = cur.left;
            } else {
                cur = cur.right;
            }
        }
        return ans;
    }

    // Find largest value strictly smaller than key
    static int predecessor(Node root, int key) {
        int ans = -1;
        Node cur = root;
        while (cur != null) {
            if (cur.val < key) {
                ans = cur.val;
                cur = cur.right;
            } else {
                cur = cur.left;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        System.out.println("pred 8: " + predecessor(r, 8) + " succ 8: " + successor(r, 8));
        System.out.println("pred 2: " + predecessor(r, 2) + " succ 14: " + successor(r, 14));
        System.out.println("pred 9: " + predecessor(r, 9) + " succ 9: " + successor(r, 9));
    }
}
