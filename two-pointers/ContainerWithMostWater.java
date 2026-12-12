/*
 * LeetCode #11 - Container With Most Water
 * https://leetcode.com/problems/container-with-most-water/
 * Pattern: two pointers
 * Approach: Use two pointers starting from both ends and move the pointer pointing to the shorter line inward.
 * Time: O(n)   Space: O(1).
 * Alt: Brute Force -> O(n^2) time, O(1) space.
 */

class Solution {
    public int containerWithMostWater(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n - 1;
        int maxArea = 0;

        while (left < right) {
            int area = Math.min(height[left],height[right]) * (right - left);
            maxArea = Math.max(area, maxArea);

            if (height[left] <= height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}