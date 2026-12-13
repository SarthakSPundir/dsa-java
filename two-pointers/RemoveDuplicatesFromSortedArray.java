/*
 * LeetCode #26 - Remove Duplicates from Sorted Array
 * https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Pattern: two pointers
 * Approach: Use two pointers to traverse the array and remove duplicates in-place.
 * Time: O(n)   Space: O(1)
 * Alt: Hash Set -> O(n) time, O(n) space, but with more complex handling of duplicates.
 */

class Solution {
    public int removeDuplicatesFromSortedArray(int[] nums) {

        int j = 1;

        for ( int i = 1; i < nums.length; i++) {
            if ( nums[i] != nums[i-1]) {
                nums[j] = nums[i];
                j++;
            }
        }

        return j;
        
    }
}