/*
 * LeetCode #1 - Two Sum
 * https://leetcode.com/problems/two-sum/
 * Pattern: Hashing
 * Approach: Use a HashMap to store elements and their indices; for each element, check if its complement exists in the map.
 * Time: O(n)   Space: O(n)
 * Alt: Sort + two pointers -> O(n log n) time, O(log n) space, mutates input.
 */

import java.util.*;
class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            int need = target - nums[i];
            if(seen.containsKey(need)){
                return new int[]{seen.get(need), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }
}