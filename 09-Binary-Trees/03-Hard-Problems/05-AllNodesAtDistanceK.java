/**
 * Problem: Return all node values at exact distance K from a target node
 * Difficulty: Medium
 * Pattern: Parent Map + BFS
 * Approach: Record parent pointers with BFS, then run radial BFS from target stopping at distance K.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class AllNodesAtDistanceK {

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

    static void buildParents(Node root, Map<Node, Node> parent) {
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node cur = q.poll();
            if (cur.left != null) { parent.put(cur.left, cur); q.offer(cur.left); }
            if (cur.right != null) { parent.put(cur.right, cur); q.offer(cur.right); }
        }
    }

    // Optimal: BFS outward from target across left, right, and parent links
    static List<Integer> distanceK(Node root, Node target, int k) {
        List<Integer> res = new ArrayList<>();
        if (root == null || target == null || k < 0) return res;
        Map<Node, Node> parent = new HashMap<>();
        buildParents(root, parent);
        Queue<Node> q = new LinkedList<>();
        Set<Node> vis = new HashSet<>();
        q.offer(target);
        vis.add(target);
        int dist = 0;
        while (!q.isEmpty()) {
            if (dist == k) break;
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                Node cur = q.poll();
                if (cur.left != null && vis.add(cur.left)) q.offer(cur.left);
                if (cur.right != null && vis.add(cur.right)) q.offer(cur.right);
                Node p = parent.get(cur);
                if (p != null && vis.add(p)) q.offer(p);
            }
            dist++;
        }
        while (!q.isEmpty()) res.add(q.poll().val);
        return res;
    }

    public static void main(String[] args) {
        Node root = sampleTree();
        System.out.println(distanceK(root, root.left, 2));
        System.out.println(distanceK(root, root.left, 0));
        System.out.println(distanceK(root, root, 1));
    }
}
