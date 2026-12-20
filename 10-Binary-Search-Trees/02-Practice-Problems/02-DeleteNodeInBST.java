/**
 * Problem: Delete a node with given key from a Binary Search Tree
 * Difficulty: Medium
 * Pattern: BST Restructuring
 * Approach: Locate key; if two children, attach right subtree to rightmost node of left subtree (or replace with inorder successor).
 * TC: O(H)
 * SC: O(H)
 */

class DeleteNodeInBST {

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

    static Node minNode(Node r) {
        while (r.left != null) r = r.left;
        return r;
    }

    // Optimal recursive delete using inorder successor for two-child case
    static Node deleteNode(Node root, int key) {
        if (root == null) return null;
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            Node succ = minNode(root.right);
            root.val = succ.val;
            root.right = deleteNode(root.right, succ.val);
        }
        return root;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        r = deleteNode(r, 8);
        System.out.println("new root: " + r.val);
        r = deleteNode(r, 2);
        System.out.println("4.left: " + r.left.left);
        System.out.println(deleteNode(null, 5));
    }
}
