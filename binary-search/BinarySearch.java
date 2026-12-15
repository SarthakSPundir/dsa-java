/*
 * LeetCode #704 - Binary Search
 * https://leetcode.com/problems/binary-search/
 * Pattern: two pointers
 * Approach: Use two pointers to find the target value in a sorted array.
 * Time: O(log n)   Space: O(1)
 * Alt: Recursive approach -> O(log n) time, O(log n) space due to recursion stack.
 */

class Solution {
    public int binarySearch(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if(nums[mid] == target){
                return mid;
            } else if (nums[mid] > target) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return -1;
    }
}