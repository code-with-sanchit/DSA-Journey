/**
 * Problem: Count total number of distinct substrings of a string (including empty substring)
 * Difficulty: Medium
 * Pattern: Suffix Trie Insertion
 * Approach: HashSet of all substrings as brute, or insert all suffixes into a Trie counting newly created nodes.
 * TC: O(N^2)
 * SC: O(N^3) brute, O(N^2) trie optimal
 */

import java.util.HashSet;
import java.util.Set;

class NumberOfDistinctSubstrings {

    // Brute: insert every substring into a HashSet
    static int countBrute(String s) {
        if (s == null) return 0;
        Set<String> set = new HashSet<>();
        set.add("");
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                set.add(s.substring(i, j));
            }
        }
        return set.size();
    }

    // Optimal: each new trie node created while inserting suffixes is a unique substring
    static class Node {
        Node[] next = new Node[26];
    }

    static int countOptimal(String s) {
        if (s == null) return 0;
        Node root = new Node();
        int count = 1; // empty substring
        for (int i = 0; i < s.length(); i++) {
            Node cur = root;
            for (int j = i; j < s.length(); j++) {
                int idx = s.charAt(j) - 'a';
                if (cur.next[idx] == null) {
                    cur.next[idx] = new Node();
                    count++;
                }
                cur = cur.next[idx];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countBrute("abab"));
        System.out.println(countOptimal("sds"));
        System.out.println(countOptimal("abc"));
    }
}
