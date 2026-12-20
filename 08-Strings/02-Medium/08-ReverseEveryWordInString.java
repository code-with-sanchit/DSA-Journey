/**
 * Problem: Reverse the characters inside each word while keeping word order intact
 * Difficulty: Easy
 * Pattern: Two Pointers In-Place Word Flip
 * Approach: Split and reverse each word as brute, or reverse word ranges in a single char array pass.
 * TC: O(N)
 * SC: O(N)
 */

class ReverseEveryWordInString {

    // Brute: split on spaces and reverse each token
    static String reverseWordsBrute(String s) {
        if (s == null || s.isEmpty()) return "";
        String[] parts = s.split(" ", -1);
        for (int i = 0; i < parts.length; i++) {
            parts[i] = new StringBuilder(parts[i]).reverse().toString();
        }
        return String.join(" ", parts);
    }

    // Optimal: reverse each word in place on a single char array
    static String reverseWordsOptimal(String s) {
        if (s == null || s.isEmpty()) return "";
        char[] arr = s.toCharArray();
        int n = arr.length, start = 0;
        for (int i = 0; i <= n; i++) {
            if (i == n || arr[i] == ' ') {
                int l = start, r = i - 1;
                while (l < r) {
                    char t = arr[l];
                    arr[l] = arr[r];
                    arr[r] = t;
                    l++;
                    r--;
                }
                start = i + 1;
            }
        }
        return new String(arr);
    }

    public static void main(String[] args) {
        System.out.println(reverseWordsBrute("Let's take a contest"));
        System.out.println(reverseWordsOptimal("God Ding"));
        System.out.println(reverseWordsOptimal("hello"));
    }
}
