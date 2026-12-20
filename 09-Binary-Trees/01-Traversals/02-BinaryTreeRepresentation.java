/**
 * Problem: Construct a binary tree from a level-order integer array
 * Difficulty: Easy
 * Pattern: Binary Tree Construction
 * Approach: Link left child at 2*i + 1 and right child at 2*i + 2 recursively or with a queue.
 * TC: O(N)
 * SC: O(N)
 */

import java.util.LinkedList;
import java.util.Queue;

class BinaryTreeRepresentation {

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

    // Brute (recursive index formula)
    static Node buildRec(int[] arr, int i) {
        if (arr == null || i >= arr.length || arr[i] == -1) return null;
        return new Node(arr[i], buildRec(arr, 2 * i + 1), buildRec(arr, 2 * i + 2));
    }

    // Optimal (queue-based level construction)
    static Node buildQueue(int[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == -1) return null;
        Node root = new Node(arr[0]);
        Queue<Node> q = new LinkedList<>();
        q.offer(root);
        int i = 1;
        while (!q.isEmpty() && i < arr.length) {
            Node cur = q.poll();
            if (i < arr.length && arr[i] != -1) {
                cur.left = new Node(arr[i]);
                q.offer(cur.left);
            }
            i++;
            if (i < arr.length && arr[i] != -1) {
                cur.right = new Node(arr[i]);
                q.offer(cur.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        Node r1 = buildRec(new int[]{1, 2, 3, 4, 5}, 0);
        Node r2 = buildQueue(new int[]{10, 20, 30, -1, 50});
        System.out.println(r1.val + " " + r1.left.right.val);
        System.out.println(r2.val + " " + r2.left.right.val);
        System.out.println(buildQueue(new int[0]));
    }
}
