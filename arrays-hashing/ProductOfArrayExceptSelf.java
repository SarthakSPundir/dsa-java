/*
 * LeetCode #238 - Product of Array Except Self
 * https://leetcode.com/problems/product-of-array-except-self/
 * Pattern: prefix and suffix products
 * Approach: Calculate the product of all elements to the left and right of each element.
 * Time: O(n)   Space: O(1)
 * Alt: Using division -> O(n) time, O(1) space, but fails if there are zeros.
 */

class Solution {
    public int[] ProductOfArrayExceptSelf(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        int prefix = 1;
        for(int i = 0; i < n; i++){
            ans[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for(int i = n-1; i >= 0; i--){
            ans[i] *= suffix;
            suffix *= nums[i];
        }
        return ans;
    }
}