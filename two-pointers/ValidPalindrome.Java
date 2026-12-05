/*
 * LeetCode #125 - Valid Palindrome
 * https://leetcode.com/problems/valid-palindrome/
 * Pattern: Two Pointers
 * Approach: Use two pointers from both ends of the string, skipping non-alphanumeric characters and comparing characters in a case-insensitive manner.
 * Time: O(n)   Space: O(1)
 */

class Solution {
    public boolean ValidPalindrome(String s) {
        if(s.isEmpty()){
            return true;
        }
        int start = 0;
        int end = s.length()-1;
        while(start <= end){
            char currs = s.charAt(start);
            char curre = s.charAt(end);
            if(!Character.isLetterOrDigit(currs)){
                start++;
            }else if(!Character.isLetterOrDigit(curre)){
                end--;
            }else{
                if(Character.toLowerCase(currs) != Character.toLowerCase(curre)){
                    return false;
                }
                start++;
                end--;
            }
        }
        return true;
    }
}

