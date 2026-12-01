/*
 * LeetCode #49 - Group Anagrams
 * https://leetcode.com/problems/group-anagrams/
 * Pattern: Hashing
 * Approach: Use a HashMap to store sorted strings as keys and lists of anagrams as values.
 * Time: O(n * m * log m)   Space: O(n * m)
 * Alt: Counting sort -> O(n * m) time, O(n * m) space, mutates input.
 */

import java.util.*;
class Solution {
    public List<List<String>> GroupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for(String s:strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }
}