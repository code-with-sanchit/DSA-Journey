/**
 * Problem: Find longest word such that every prefix of it also exists in the word array (lexicographically smallest on tie)
 * Difficulty: Medium
 * Pattern: Trie Prefix Verification
 * Approach: Insert all words into a Trie, then verify every node along each word path has isEnd == true.
 * TC: O(total chars)
 * SC: O(total chars)
 */

class LongestStringWithAllPrefixes {

    static class Node {
        Node[] next = new Node[26];
        boolean isEnd = false;
    }

    static String longestCompleteString(String[] words) {
        if (words == null || words.length == 0) return "None";
        Node root = new Node();
        for (String w : words) {
            Node cur = root;
            for (int i = 0; i < w.length(); i++) {
                int idx = w.charAt(i) - 'a';
                if (cur.next[idx] == null) cur.next[idx] = new Node();
                cur = cur.next[idx];
            }
            cur.isEnd = true;
        }
        String best = "";
        for (String w : words) {
            Node cur = root;
            boolean ok = true;
            for (int i = 0; i < w.length(); i++) {
                cur = cur.next[w.charAt(i) - 'a'];
                if (!cur.isEnd) { ok = false; break; }
            }
            if (ok && (w.length() > best.length() || (w.length() == best.length() && w.compareTo(best) < 0))) {
                best = w;
            }
        }
        return best.isEmpty() ? "None" : best;
    }

    public static void main(String[] args) {
        System.out.println(longestCompleteString(new String[]{"n", "ni", "nin", "ninj", "ninja", "ninga"}));
        System.out.println(longestCompleteString(new String[]{"ab", "bc"}));
    }
}
