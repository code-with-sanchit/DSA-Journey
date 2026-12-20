/**
 * Problem: Find all leader elements (greater than every element to their right)
 * Difficulty: Easy
 * Pattern: Suffix Maximum Scan
 * Approach: Check elements to the right for each index as brute, or scan right-to-left keeping running max.
 * TC: O(N^2) brute, O(N) optimal
 * SC: O(N) for output list
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class LeadersInArray {

    // Brute: verify no element on the right is larger
    static List<Integer> leadersBrute(int[] arr) {
        List<Integer> res = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return res;
        }
        for (int i = 0; i < arr.length; i++) {
            boolean isLeader = true;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    isLeader = false;
                    break;
                }
            }
            if (isLeader) {
                res.add(arr[i]);
            }
        }
        return res;
    }
}
