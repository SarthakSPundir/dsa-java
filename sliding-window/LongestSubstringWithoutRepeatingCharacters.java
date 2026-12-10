/*
 * LeetCode #3 - Longest Substring Without Repeating Characters
 * https://leetcode.com/problems/longest-substring-without-repeating-characters/
 * Pattern: sliding window
 * Approach: Use two pointers to maintain a window of unique characters and update the maximum length.
 * Time: O(n)   Space: O(min(m, n)) where m is the size of the character set.
 * Alt: Hash Set -> O(n) time, O(min(m, n)) space.
 */

import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int maxLength = 0;
        Map<Character, Integer> lastIndex = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastIndex.containsKey(c) && lastIndex.get(c) >= left) {
                left = lastIndex.get(c) + 1;
            }
            maxLength = Math.max(maxLength, right - left + 1);
            lastIndex.put(c, right);
        }
        
        return maxLength;
    }
}