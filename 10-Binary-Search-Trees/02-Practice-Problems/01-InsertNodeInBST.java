/**
 * Problem: Insert a new value into a Binary Search Tree
 * Difficulty: Medium
 * Pattern: BST Insertion
 * Approach: Walk down recursively or iteratively until hitting a null child slot and attach new node.
 * TC: O(H)
 * SC: O(H) recursive, O(1) iterative
 */

class InsertNodeInBST {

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

    // Recursive insertion
    static Node insertRec(Node root, int val) {
        if (root == null) return new Node(val);
        if (val < root.val) root.left = insertRec(root.left, val);
        else if (val > root.val) root.right = insertRec(root.right, val);
        return root;
    }

    // Optimal iterative insertion in O(1) space
    static Node insertIter(Node root, int val) {
        if (root == null) return new Node(val);
        Node cur = root;
        while (true) {
            if (val < cur.val) {
                if (cur.left == null) { cur.left = new Node(val); break; }
                cur = cur.left;
            } else if (val > cur.val) {
                if (cur.right == null) { cur.right = new Node(val); break; }
                cur = cur.right;
            } else {
                break;
            }
        }
        return root;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        insertRec(r, 5);
        insertIter(r, 13);
        System.out.println(r.left.right.left.val);
        System.out.println(r.right.right.left.val);
        System.out.println(insertIter(null, 7).val);
    }
}
