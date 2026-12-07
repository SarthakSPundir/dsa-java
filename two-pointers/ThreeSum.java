/*
 * LeetCode #15 - 3Sum
 * https://leetcode.com/problems/3sum/
 * Pattern: two pointers
 * Approach: Sort the array and use two pointers to find triplets that sum to zero.
 * Time: O(n^2)   Space: O(1)
 * Alt: Hash Set -> O(n^2) time, O(n) space, but with more complex handling of duplicates.
 */

import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        if(nums[0] > 0 || nums[n - 1] < 0){
            return ans;
        }

        for (int i = 0; i < n - 2; i++){
            if (nums[i] > 0) break;
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            int s = i + 1;
            int e = n - 1;
            while (s < e){
                int sum = nums[i] + nums[s] + nums[e];
                if (sum == 0){
                    ans.add(Arrays.asList(nums[i], nums[s], nums[e]));
                    s++;
                    while(s < e && nums[s] == nums[s - 1]){
                        s++;
                    }
                }else if (sum < 0){
                    s++;
                }else{
                    e--;
                }
            }
        }
        return ans;
    }
}