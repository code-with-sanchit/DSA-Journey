/**
 * Problem: Remove K digits from a numeric string to form the smallest possible number
 * Difficulty: Medium
 * Pattern: Greedy Monotonic Increasing Stack
 * Approach: Pop larger previous digits while removals remain, trim remaining k from end, strip leading zeros.
 * TC: O(N)
 * SC: O(N)
 */

class RemoveKDigits {

    // Optimal: use StringBuilder as a monotonic increasing digit stack
    static String removeKdigits(String num, int k) {
        if (num == null || num.isEmpty() || k >= num.length()) return "0";
        if (k <= 0) return num;
        StringBuilder st = new StringBuilder();
        for (int i = 0; i < num.length(); i++) {
            char c = num.charAt(i);
            while (k > 0 && st.length() > 0 && st.charAt(st.length() - 1) > c) {
                st.deleteCharAt(st.length() - 1);
                k--;
            }
            st.append(c);
        }
        while (k > 0 && st.length() > 0) {
            st.deleteCharAt(st.length() - 1);
            k--;
        }
        int start = 0;
        while (start < st.length() && st.charAt(start) == '0') start++;
        return (start == st.length()) ? "0" : st.substring(start);
    }

    public static void main(String[] args) {
        System.out.println(removeKdigits("1432219", 3));
        System.out.println(removeKdigits("10200", 1));
        System.out.println(removeKdigits("10", 2));
    }
}
