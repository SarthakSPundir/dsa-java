package Contest;
import java.util.*;
class Solution {
    public int minimumOperationsToMakeArrayPalindrome(int[] nums) {
        Map<Integer, Integer> parent = new HashMap<>();
        for(int num:nums){
            parent.put(num,num);
        }
        int s= 0;
        int e = nums.length - 1;
        while(s < e){
            int x = nums[s];
            int y = nums[e];
            if(x != y){
                union(x, y, parent);
            }
            s++;
            e--;
        }
        Set<Integer> st = new HashSet<>();
        for(int num: nums){
            st.add(find(num,parent));
        }
        return DistinctCount(nums) - st.size();
        
    }
    private int find(int x, Map<Integer, Integer> parent){
        if(parent.get(x) != x){
            parent.put(x, find(parent.get(x), parent));
        }
        return parent.get(x);
    }
    private void union(int x, int y, Map<Integer, Integer> parent){
        int rootx = find(x, parent);
        int rooty = find(y, parent);

        if(rootx != rooty){
            parent.put(rootx, rooty);
        }
    }
    private int DistinctCount(int[] nums){
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        return set.size();
    }
}