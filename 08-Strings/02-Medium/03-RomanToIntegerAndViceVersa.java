/**
 * Problem: Convert Roman numerals to integer and integer (1..3999) back to Roman numeral
 * Difficulty: Easy
 * Pattern: Greedy Value Table
 * Approach: Subtract when smaller symbol precedes larger for romanToInt; greedily subtract largest symbols for intToRoman.
 * TC: O(N) for romanToInt, O(1) bounded for intToRoman
 * SC: O(1)
 */

class RomanToIntegerAndViceVersa {

    static int val(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    // Roman numeral to integer
    static int romanToInt(String s) {
        if (s == null || s.isEmpty()) return 0;
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int cur = val(s.charAt(i));
            if (i + 1 < s.length() && cur < val(s.charAt(i + 1))) {
                total -= cur;
            } else {
                total += cur;
            }
        }
        return total;
    }

    // Integer (1..3999) to Roman numeral using greedy descending table
    static String intToRoman(int num) {
        if (num <= 0 || num > 3999) return "";
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] syms = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                sb.append(syms[i]);
                num -= values[i];
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(romanToInt("MCMXCIV"));
        System.out.println(intToRoman(1994));
        System.out.println(romanToInt(intToRoman(58)));
    }
}
