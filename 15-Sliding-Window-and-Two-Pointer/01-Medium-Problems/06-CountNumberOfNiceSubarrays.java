/**
 * Problem: Count contiguous subarrays containing exactly K odd numbers
 * Difficulty: Medium
 * Pattern: Sliding Window (atMost(k) - atMost(k - 1))
 * Approach: Treat odd numbers as 1 and even numbers as 0; count subarrays summing to K in O(1) space.
 * TC: O(N)
 * SC: O(1)
 */

class CountNumberOfNiceSubarrays {

    static int atMostOdd(int[] nums, int k) {
        if (k < 0) return 0;
        int left = 0, odds = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            odds += (nums[right] & 1);
            while (odds > k) odds -= (nums[left++] & 1);
            total += (right - left + 1);
        }
        return total;
    }

    static int numberOfSubarrays(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 0) return 0;
        return atMostOdd(nums, k) - atMostOdd(nums, k - 1);
    }

    public static void main(String[] args) {
        System.out.println(numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3));
        System.out.println(numberOfSubarrays(new int[]{2, 4, 6}, 1));
        System.out.println(numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2));
    }
}
