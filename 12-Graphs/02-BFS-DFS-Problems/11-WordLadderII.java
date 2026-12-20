/**
 * Problem: Return all shortest transformation sequences from beginWord to endWord
 * Difficulty: Hard
 * Pattern: Level-by-Level BFS + Backtracking
 * Approach: Use BFS to record shortest distances/parents map, then backtrack from endWord to beginWord.
 * TC: O(N * L * 26 + total output paths)
 * SC: O(N * L)
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

class WordLadderII {

    static void backtrack(String cur, String begin, Map<String, List<String>> parents,
                          List<String> path, List<List<String>> res) {
        if (cur.equals(begin)) {
            List<String> seq = new ArrayList<>(path);
            Collections.reverse(seq);
            res.add(seq);
            return;
        }
        List<String> ps = parents.get(cur);
        if (ps == null) return;
        for (String p : ps) {
            path.add(p);
            backtrack(p, begin, parents, path, res);
            path.remove(path.size() - 1);
        }
    }

    static List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> res = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return res;
        Map<String, List<String>> parents = new HashMap<>();
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        dict.remove(beginWord);
        boolean found = false;
        while (!q.isEmpty() && !found) {
            int sz = q.size();
            Set<String> levelUsed = new HashSet<>();
            for (int i = 0; i < sz; i++) {
                String word = q.poll();
                char[] chars = word.toCharArray();
                for (int p = 0; p < chars.length; p++) {
                    char orig = chars[p];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        chars[p] = c;
                        String next = new String(chars);
                        if (dict.contains(next)) {
                            if (next.equals(endWord)) found = true;
                            if (levelUsed.add(next)) q.offer(next);
                            parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                        }
                    }
                    chars[p] = orig;
                }
            }
            dict.removeAll(levelUsed);
        }
        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);
            backtrack(endWord, beginWord, parents, path, res);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findLadders("hit", "cog", Arrays.asList("hot","dot","dog","lot","log","cog")));
        System.out.println(findLadders("a", "c", Arrays.asList("a","b","c")));
    }
}
