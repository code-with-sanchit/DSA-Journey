/**
 * Problem: Find floor (largest <= key) and ceil (smallest >= key) in a BST
 * Difficulty: Medium
 * Pattern: BST Guided Walk
 * Approach: Descend BST tracking best valid candidate along the path; return -1 if absent.
 * TC: O(H)
 * SC: O(1)
 */

class FloorAndCeilInBST {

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

    // Floor: greatest value <= key
    static int findFloor(Node root, int key) {
        int floor = -1;
        Node cur = root;
        while (cur != null) {
            if (cur.val == key) return key;
            if (cur.val < key) {
                floor = cur.val;
                cur = cur.right;
            } else {
                cur = cur.left;
            }
        }
        return floor;
    }
}
