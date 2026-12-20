/**
 * Problem: Implement Trie II supporting insert, countWordsEqualTo, countWordsStartingWith, and erase
 * Difficulty: Medium
 * Pattern: Counted Trie
 * Approach: Track prefixCount and endCount at each trie node for O(L) queries and deletion.
 * TC: O(L) per operation
 * SC: O(total characters inserted)
 */

class ImplementTrieII {

    static class Node {
        Node[] next = new Node[26];
        int prefixCount = 0;
        int endCount = 0;
    }

    private final Node root = new Node();

    void insert(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (cur.next[idx] == null) cur.next[idx] = new Node();
            cur = cur.next[idx];
            cur.prefixCount++;
        }
        cur.endCount++;
    }

    int countWordsEqualTo(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (cur.next[idx] == null) return 0;
            cur = cur.next[idx];
        }
        return cur.endCount;
    }

    int countWordsStartingWith(String prefix) {
        Node cur = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (cur.next[idx] == null) return 0;
            cur = cur.next[idx];
        }
        return cur.prefixCount;
    }

    void erase(String word) {
        if (countWordsEqualTo(word) == 0) return;
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            cur = cur.next[word.charAt(i) - 'a'];
            cur.prefixCount--;
        }
        cur.endCount--;
    }

    public static void main(String[] args) {
        ImplementTrieII t = new ImplementTrieII();
        t.insert("apple"); t.insert("apple"); t.insert("app");
        System.out.println(t.countWordsEqualTo("apple"));
        System.out.println(t.countWordsStartingWith("app"));
        t.erase("apple");
        System.out.println(t.countWordsEqualTo("apple"));
    }
}
