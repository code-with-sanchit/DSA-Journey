/**
 * Problem: Find all pairs of nodes in a sorted doubly linked list that sum to target
 * Difficulty: Easy
 * Pattern: Two Pointers on DLL
 * Approach: Nested scan as brute, or left/right pointers moving inward from head and tail as optimal.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) extra
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class FindPairsWithGivenSum {

    static class DNode {
        int data;
        DNode prev;
        DNode next;
        DNode(int data) { this.data = data; }
    }

    static DNode fromArray(int[] arr) {
        if (arr == null || arr.length == 0) return null;
        DNode head = new DNode(arr[0]);
        DNode cur = head;
        for (int i = 1; i < arr.length; i++) {
            DNode node = new DNode(arr[i]);
            cur.next = node;
            node.prev = cur;
            cur = node;
        }
        return head;
    }

    static String toStr(DNode head) {
        StringBuilder sb = new StringBuilder();
        DNode cur = head;
        while (cur != null) {
            sb.append(cur.data).append(" <-> ");
            cur = cur.next;
        }
        return sb.append("null").toString();
    }

    // Brute: compare every node with nodes after it
    static List<int[]> pairsBrute(DNode head, int target) {
        List<int[]> res = new ArrayList<>();
        for (DNode p = head; p != null; p = p.next) {
            for (DNode q = p.next; q != null; q = q.next) {
                if (p.data + q.data == target) {
                    res.add(new int[]{p.data, q.data});
                } else if (p.data + q.data > target) {
                    break;
                }
            }
        }
        return res;
    }

    // Optimal: two pointers walk inward from head and tail
    static List<int[]> pairsOptimal(DNode head, int target) {
        List<int[]> res = new ArrayList<>();
        if (head == null || head.next == null) return res;
        DNode left = head, right = head;
        while (right.next != null) right = right.next;
        while (left != right && right.next != left) {
            int sum = left.data + right.data;
            if (sum == target) {
                res.add(new int[]{left.data, right.data});
                left = left.next;
                right = right.prev;
            } else if (sum < target) {
                left = left.next;
            } else {
                right = right.prev;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        DNode h = fromArray(new int[]{1, 2, 3, 4, 9});
        for (int[] p : pairsBrute(h, 5)) System.out.print(Arrays.toString(p) + " ");
        System.out.println();
        for (int[] p : pairsOptimal(h, 5)) System.out.print(Arrays.toString(p) + " ");
        System.out.println();
        System.out.println(pairsOptimal(fromArray(new int[]{1, 2}), 10).size());
    }
}
