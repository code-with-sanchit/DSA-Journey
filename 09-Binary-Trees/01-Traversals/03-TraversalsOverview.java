/**
 * Problem: Demonstrate Preorder, Inorder, Postorder, and Level-order binary tree traversals
 * Difficulty: Easy
 * Pattern: DFS & BFS Traversals
 * Approach: Recursive DFS orders (Root-L-R, L-Root-R, L-R-Root) plus BFS using a queue.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class TraversalsOverview {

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

    static void preorder(Node r, List<Integer> out) {
        if (r == null) return;
        out.add(r.val);
        preorder(r.left, out);
        preorder(r.right, out);
    }

    static void inorder(Node r, List<Integer> out) {
        if (r == null) return;
        inorder(r.left, out);
        out.add(r.val);
        inorder(r.right, out);
    }

    static void postorder(Node r, List<Integer> out) {
        if (r == null) return;
        postorder(r.left, out);
        postorder(r.right, out);
        out.add(r.val);
    }
}
