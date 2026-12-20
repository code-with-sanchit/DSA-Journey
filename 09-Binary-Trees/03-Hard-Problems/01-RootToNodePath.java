/**
 * Problem: Find the path from root to a target node value in a binary tree
 * Difficulty: Medium
 * Pattern: DFS Backtracking
 * Approach: Push node on path, return true on match or child match, otherwise pop while backtracking.
 * TC: O(N)
 * SC: O(H)
 */

import java.util.ArrayList;
import java.util.List;

class RootToNodePath {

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

    // Backtracking DFS returning true once target is located
    static boolean find(Node r, int target, List<Integer> path) {
        if (r == null) return false;
        path.add(r.val);
        if (r.val == target) return true;
        if (find(r.left, target, path) || find(r.right, target, path)) return true;
        path.remove(path.size() - 1);
        return false;
    }

    static List<Integer> getPath(Node root, int target) {
        List<Integer> path = new ArrayList<>();
        find(root, target, path);
        return path;
    }

    public static void main(String[] args) {
        Node root = sampleTree();
        System.out.println(getPath(root, 5));
        System.out.println(getPath(root, 6));
        System.out.println(getPath(root, 99));
    }
}
