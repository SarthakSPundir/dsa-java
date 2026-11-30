/*
 * LeetCode #242 - Valid Anagrams
 * https://leetcode.com/problems/valid-anagram/
 * Pattern: Hashing
 * Approach: Create count array for each alphabet with 0, Parse through both arrays increase for string s and decrease for t, if count arr have count>0 at any index return false.
 * Time: O(n)   Space: O(1)
 * Alt: Sort + compare -> O(n log n) time, O(n) space.
 */

class ValidAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        int[] count = new int[26];
        for(int i = 0; i < s.length(); i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }
        for(int c : count){
            if(c != 0){
                return false;
            }
        }
        return true;
    }
}