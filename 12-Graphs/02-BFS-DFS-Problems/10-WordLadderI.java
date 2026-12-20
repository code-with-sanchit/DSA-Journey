/**
 * Problem: Find length of shortest transformation sequence from beginWord to endWord changing 1 letter per step
 * Difficulty: Hard
 * Pattern: Shortest Path BFS
 * Approach: Use BFS mutating each position a..z and removing visited words from HashSet.
 * TC: O(N * L * 26)
 * SC: O(N * L)
 */

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class WordLadderI {

    static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord == null || endWord == null || wordList == null) return 0;
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        dict.remove(beginWord);
        int steps = 1;
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int i = 0; i < sz; i++) {
                String word = q.poll();
                if (word.equals(endWord)) return steps;
                char[] chars = word.toCharArray();
                for (int p = 0; p < chars.length; p++) {
                    char orig = chars[p];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        chars[p] = c;
                        String next = new String(chars);
                        if (dict.remove(next)) {
                            q.offer(next);
                        }
                    }
                    chars[p] = orig;
                }
            }
            steps++;
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(ladderLength("hit", "cog", Arrays.asList("hot","dot","dog","lot","log","cog")));
        System.out.println(ladderLength("hit", "cog", Arrays.asList("hot","dot","dog","lot","log")));
    }
}
