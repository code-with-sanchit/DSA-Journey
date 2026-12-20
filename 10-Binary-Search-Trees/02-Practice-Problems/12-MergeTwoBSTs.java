/**
 * Problem: Return sorted merged list of all elements from two BSTs
 * Difficulty: Medium
 * Pattern: Inorder Merge
 * Approach: Collect both inorder traversals and merge two sorted lists in linear time.
 * TC: O(M + N)
 * SC: O(M + N)
 */

import java.util.ArrayList;
import java.util.List;

class MergeTwoBSTs {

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

    static void inorder(Node r, List<Integer> out) {
        if (r == null) return;
        inorder(r.left, out);
        out.add(r.val);
        inorder(r.right, out);
    }

    // Optimal linear merge of two BST inorder lists
    static List<Integer> merge(Node r1, Node r2) {
        List<Integer> a = new ArrayList<>(), b = new ArrayList<>(), res = new ArrayList<>();
        inorder(r1, a);
        inorder(r2, b);
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            res.add((a.get(i) <= b.get(j)) ? a.get(i++) : b.get(j++));
        }
        while (i < a.size()) res.add(a.get(i++));
        while (j < b.size()) res.add(b.get(j++));
        return res;
    }

    public static void main(String[] args) {
        Node a = new Node(2, new Node(1), new Node(4));
        Node b = new Node(1, new Node(0), new Node(3));
        System.out.println(merge(a, b));
        System.out.println(merge(sampleBST(), null));
    }
}
