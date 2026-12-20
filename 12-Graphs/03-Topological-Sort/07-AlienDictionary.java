/**
 * Problem: Derive character ordering from a sorted alien dictionary of K lowercase letters
 * Difficulty: Hard
 * Pattern: Topological Sort (Kahn's BFS)
 * Approach: Add directed edge at first differing char between adjacent words, reject prefix contradiction, run Kahn's.
 * TC: O(N * L + K)
 * SC: O(K + E)
 */

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class AlienDictionary {

    static String alienOrder(String[] dict, int k) {
        if (dict == null || dict.length == 0 || k <= 0) return "";
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < k; i++) adj.add(new ArrayList<>());
        int[] indeg = new int[k];
        for (int i = 0; i < dict.length - 1; i++) {
            String w1 = dict[i], w2 = dict[i + 1];
            int minLen = Math.min(w1.length(), w2.length());
            boolean foundDiff = false;
            for (int j = 0; j < minLen; j++) {
                if (w1.charAt(j) != w2.charAt(j)) {
                    int u = w1.charAt(j) - 'a', v = w2.charAt(j) - 'a';
                    adj.get(u).add(v);
                    indeg[v]++;
                    foundDiff = true;
                    break;
                }
            }
            if (!foundDiff && w1.length() > w2.length()) return "";
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < k; i++) if (indeg[i] == 0) q.offer(i);
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            int u = q.poll();
            sb.append((char) ('a' + u));
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) q.offer(v);
            }
        }
        return (sb.length() == k) ? sb.toString() : "";
    }

    public static void main(String[] args) {
        System.out.println(alienOrder(new String[]{"baa", "abcd", "abca", "cab", "cad"}, 4));
        System.out.println(alienOrder(new String[]{"caa", "aaa", "aab"}, 3));
    }
}
