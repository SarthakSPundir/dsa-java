/*
 * LeetCode #169 - Majority Element
 * https://leetcode.com/problems/majority-element/
 * * Pattern: Boyer-Moore Majority Vote Algorithm
 * Approach: Maintain a candidate for the majority element and a count. Iterate through the array, updating the candidate and count based on comparisons.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public int MajorityElement(int[] nums) {
        int count = 0;
        int ans = 0;
        for(int num:nums){
            if(count == 0){
                ans = num;
                count++;
            }else if(ans == num){
                count++;
            }else{
                count--;
            }
        }
        return ans;
    }
}


