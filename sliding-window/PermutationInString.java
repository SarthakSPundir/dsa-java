/*
 * LeetCode #567 - Permutation in String
 * https://leetcode.com/problems/permutation-in-string/
 * Pattern: sliding window
 * Approach: Use a sliding window to check if any permutation of the first string exists as a substring in the second string.
 * Time: O(n)   Space: O(1)
 * Alt: Hash Set -> O(n) time, O(n) space, but with more complex handling of duplicates.
 */

class Solution {
    public boolean permutationInString(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int window = s1.length();
        int[] count = new int[26];

        for (int i = 0; i < window; i++) {
            int index = s1.charAt(i) - 'a';
            count[index]++;
        }

        int i = 0;
        int[] count2 = new int[26];

        while (i < window) {
            int index = s2.charAt(i) - 'a';
            count2[index]++;
            i++;
        }

        if (isEqual(count, count2)) {
            return true;
        }

        while (i < s2.length()) {
            int index = s2.charAt(i) - 'a';
            count2[index]++;

            int oldIndex = s2.charAt(i - window) - 'a';
            count2[oldIndex]--;

            i++;

            if (isEqual(count, count2)) {
                return true;
            }
        }

        return false;
    }

    private boolean isEqual (int[] a, int[] b) {
        for (int i = 0; i < 26; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }
}