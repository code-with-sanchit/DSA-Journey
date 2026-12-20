/**
 * Problem: Implement a BST iterator yielding values in ascending inorder using O(H) space
 * Difficulty: Medium
 * Pattern: Controlled Stack Inorder
 * Approach: Push left spine onto stack; on next(), pop top and push left spine of its right child.
 * TC: O(1) amortized next(), O(1) hasNext()
 * SC: O(H)
 */

import java.util.Stack;

class BSTIterator {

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

    private final Stack<Node> st = new Stack<>();

    BSTIterator(Node root) {
        pushLeft(root);
    }

    private void pushLeft(Node node) {
        while (node != null) {
            st.push(node);
            node = node.left;
        }
    }

    // Optimal O(H) space iterator methods
    boolean hasNext() {
        return !st.isEmpty();
    }

    int next() {
        if (st.isEmpty()) return -1;
        Node cur = st.pop();
        if (cur.right != null) pushLeft(cur.right);
        return cur.val;
    }

    public static void main(String[] args) {
        BSTIterator it = new BSTIterator(sampleBST());
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();
        System.out.println("empty next: " + it.next());
    }
}
