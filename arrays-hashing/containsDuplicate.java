/*
 * LeetCode #217 - Contains Duplicate
 * https://leetcode.com/problems/contains-duplicate/
 * Pattern: Hashing
 * Approach: Add each number to a HashSet; add() returns false if seen before.
 * Time: O(n)   Space: O(n)
 * Alt: Sort + check neighbours -> O(n log n) time, O(log n) space, mutates input.
 */

import java.util.*;
class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int x:nums){
            if(!set.add(x)){
                return true;
            }
        }
        return false;
    }
}