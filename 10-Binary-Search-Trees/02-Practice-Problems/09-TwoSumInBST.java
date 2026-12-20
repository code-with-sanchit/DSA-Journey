/**
 * Problem: Determine if any two distinct nodes in a BST sum to target K
 * Difficulty: Easy
 * Pattern: Two BST Iterators (Two Pointers)
 * Approach: Flatten inorder list and run two pointers as brute, or use forward/backward BST iterators in O(H) space.
 * TC: O(N)
 * SC: O(N) brute, O(H) optimal
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class TwoSumInBST {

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

    // Brute: store inorder traversal and use two pointers
    static void inorder(Node r, List<Integer> vals) {
        if (r == null) return;
        inorder(r.left, vals);
        vals.add(r.val);
        inorder(r.right, vals);
    }

    static boolean findBrute(Node root, int k) {
        List<Integer> vals = new ArrayList<>();
        inorder(root, vals);
        int l = 0, r = vals.size() - 1;
        while (l < r) {
            int sum = vals.get(l) + vals.get(r);
            if (sum == k) return true;
            if (sum < k) l++;
            else r--;
        }
        return false;
    }

    // Optimal: ascending and descending BST iterators achieve O(H) space
    static class Iter {
        private final Stack<Node> st = new Stack<>();
        private final boolean reverse;

        Iter(Node root, boolean reverse) {
            this.reverse = reverse;
            pushAll(root);
        }

        private void pushAll(Node n) {
            while (n != null) {
                st.push(n);
                n = reverse ? n.right : n.left;
            }
        }

        int next() {
            Node cur = st.pop();
            pushAll(reverse ? cur.left : cur.right);
            return cur.val;
        }
    }

    static boolean findOptimal(Node root, int k) {
        if (root == null) return false;
        Iter left = new Iter(root, false), right = new Iter(root, true);
        int i = left.next(), j = right.next();
        while (i < j) {
            int sum = i + j;
            if (sum == k) return true;
            if (sum < k) i = left.next();
            else j = right.next();
        }
        return false;
    }

    public static void main(String[] args) {
        Node r = sampleBST();
        System.out.println(findBrute(r, 16));
        System.out.println(findOptimal(r, 18));
        System.out.println(findOptimal(r, 99));
    }
}
