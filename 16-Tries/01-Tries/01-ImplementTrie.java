/**
 * Problem: Implement a Trie (prefix tree) supporting insert, search, and startsWith
 * Difficulty: Medium
 * Pattern: 26-Way Trie Node
 * Approach: Store child pointers array[26] and boolean isEnd flag at each node.
 * TC: O(L) per operation
 * SC: O(total characters inserted)
 */

class ImplementTrie {

    static class Node {
        Node[] next = new Node[26];
        boolean isEnd = false;
    }

    private final Node root = new Node();

    void insert(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (cur.next[idx] == null) cur.next[idx] = new Node();
            cur = cur.next[idx];
        }
        cur.isEnd = true;
    }

    boolean search(String word) {
        Node cur = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (cur.next[idx] == null) return false;
            cur = cur.next[idx];
        }
        return cur.isEnd;
    }

    boolean startsWith(String prefix) {
        Node cur = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (cur.next[idx] == null) return false;
            cur = cur.next[idx];
        }
        return true;
    }

    public static void main(String[] args) {
        ImplementTrie trie = new ImplementTrie();
        trie.insert("apple");
        System.out.println(trie.search("apple"));
        System.out.println(trie.search("app"));
        System.out.println(trie.startsWith("app"));
    }
}
