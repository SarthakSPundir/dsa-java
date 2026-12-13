/*
 * LeetCode #209 - Minimum Size Subarray Sum
 * https://leetcode.com/problems/minimum-size-subarray-sum/
 * Pattern: two pointers
 * Approach: Use two pointers to find the minimum length subarray with sum >= target.
 * Time: O(n)   Space: O(1)
 * Alt: Sliding Window -> O(n) time, O(1) space, but with more complex handling of window boundaries.
 */

class Solution {
    public int minimumSizeSubarraySum(int target, int[] nums) {

        int len = Integer.MAX_VALUE;
        int left = 0;
        int currSum = 0;

        for ( int right = 0; right < nums.length; right++) {
            currSum += nums[right];

            while ( currSum >= target) {
                len = Math.min(len, right - left + 1);
                currSum -= nums[left];
                left++;
            }
        }

        return len != Integer.MAX_VALUE ? len : 0;
        
    }
}

