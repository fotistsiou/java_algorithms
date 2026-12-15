package fotistsiou.java.algorithms.leetcode.arrayshashing.p0001_twosum;

/**
 * 1. Two Sum
 * ----------
 * Link:    https://leetcode.com/problems/two-sum/
 * Pattern: Arrays &amp; Hashing
 * Big-O:   O(n²) time / O(1) space
 * Date:    15/12/2026
 * Session: Solve
 */

public class TwoSumBruteForce {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }
}
