/*
 * LeetCode #347 - Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 * Pattern: Bucket Sort
 * Approach: Use a HashMap to count frequencies, then place elements in buckets based on their frequencies.
 * Time: O(n)   Space: O(n)
 */

import java.util.*;
class Solution {
    public int[] TopKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> count = new HashMap<>();
        
        for(int num:nums){
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] buckets = new ArrayList[n+1];
        for(Map.Entry<Integer, Integer> entry:count.entrySet()){
            int freq = entry.getValue();
            int key = entry.getKey();
            if(buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }
        int[] ans = new int[k];
        int index = 0;

        for(int i = buckets.length - 1; i >= 1 && index < k; i--){
            if(buckets[i] != null){
                for (int num:buckets[i]){
                    ans[index++] = num;
                    if(index == k){
                        break;
                    }
                }
            }
        }
        return ans;
    }
}