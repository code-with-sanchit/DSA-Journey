/**
 * Problem: Serialize a binary tree to a string and deserialize it back to the original tree
 * Difficulty: Hard
 * Pattern: Level-Order BFS Encoding
 * Approach: Encode null children as '#' separated by commas during BFS and rebuild with a queue.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.LinkedList;
import java.util.Queue;

class SerializeAndDeserialize {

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

    // Serialize using level-order BFS with '#' markers for nulls
    static String serialize(Node root) {
        if (root == null) return "";
        StringBuilder sb = new StringBuilder();
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            Node cur = q.poll();
            if (cur == null) {
                sb.append("#,");
                continue;
            }
            sb.append(cur.val).append(',');
            q.offer(cur.left);
            q.offer(cur.right);
        }
        return sb.toString();
    }
}
