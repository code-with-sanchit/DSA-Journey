/**
 * Problem: Count subarrays whose bitwise XOR equals K
 * Difficulty: Hard
 * Pattern: Prefix XOR + HashMap
 * Approach: Check every subarray XOR as brute, or count prefix XOR frequencies using xr ^ k lookup.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(1) brute, O(N) optimal
 */

import java.util.HashMap;
import java.util.Map;

class CountSubarraysWithXorK {

    // Brute: evaluate XOR for every subarray [i..j]
    static int countBrute(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int cnt = 0;
        for (int i = 0; i < arr.length; i++) {
            int xr = 0;
            for (int j = i; j < arr.length; j++) {
                xr ^= arr[j];
                if (xr == k) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    // Optimal: store prefix XOR counts and look up xr ^ k
    static int countOptimal(int[] arr, int k) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int xr = 0;
        int cnt = 0;
        for (int num : arr) {
            xr ^= num;
            cnt += freq.getOrDefault(xr ^ k, 0);
            freq.put(xr, freq.getOrDefault(xr, 0) + 1);
        }
        return cnt;
    }

    public static void main(String[] args) {
        System.out.println(countBrute(new int[]{4, 2, 2, 6, 4}, 6));
        System.out.println(countOptimal(new int[]{5, 6, 7, 8, 9}, 5));
        System.out.println(countOptimal(new int[]{1, 1, 1}, 1));
    }
}
