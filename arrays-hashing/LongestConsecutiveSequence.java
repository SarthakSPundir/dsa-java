/*
 * LeetCode #128 - Longest Consecutive Sequence
 * https://leetcode.com/problems/longest-consecutive-sequence/
 * Pattern: HashSet
 * Approach: Use a HashSet to store all numbers, then for each number, check if it's the start of a sequence.
 * Time: O(n)   Space: O(n)
 * Alt: Sorting -> O(n log n) time, O(1) space, but requires sorting.
 */

import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for(int num : nums){
            numSet.add(num);
        }
        int longest = 0;
        for(int num : numSet){
            if(!numSet.contains(num - 1)){
                int length = 1;

                while(numSet.contains(num + length)){
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }
        return longest;
    }
}
