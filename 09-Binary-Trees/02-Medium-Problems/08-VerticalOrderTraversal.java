/**
 * Problem: Return vertical order traversal sorting ties by row then node value
 * Difficulty: Hard
 * Pattern: BFS + Coordinate TreeMap
 * Approach: Track (node, row, col) in BFS; store values in TreeMap<col, TreeMap<row, PriorityQueue>>.
 * TC: O(N log N)
 * SC: O(N)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;

class VerticalOrderTraversal {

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

    static class State {
        Node node;
        int row, col;
        State(Node node, int row, int col) { this.node = node; this.row = row; this.col = col; }
    }

    // Optimal: group by column, then row, then sorted value
    static List<List<Integer>> verticalOrder(Node root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        Queue<State> q = new LinkedList<>();
        q.offer(new State(root, 0, 0));
        while (!q.isEmpty()) {
            State s = q.poll();
            map.computeIfAbsent(s.col, k -> new TreeMap<>())
               .computeIfAbsent(s.row, k -> new PriorityQueue<>())
               .offer(s.node.val);
            if (s.node.left != null) q.offer(new State(s.node.left, s.row + 1, s.col - 1));
            if (s.node.right != null) q.offer(new State(s.node.right, s.row + 1, s.col + 1));
        }
        for (TreeMap<Integer, PriorityQueue<Integer>> rows : map.values()) {
            List<Integer> colList = new ArrayList<>();
            for (PriorityQueue<Integer> pq : rows.values()) {
                while (!pq.isEmpty()) colList.add(pq.poll());
            }
            res.add(colList);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(verticalOrder(sampleTree()));
        System.out.println(verticalOrder(new Node(3, new Node(9), new Node(20, new Node(15), new Node(7)))));
        System.out.println(verticalOrder(null));
    }
}
