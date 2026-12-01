/*
 * LeetCode #121 - Best Time to Buy and Sell Stock
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * Pattern: sliding window
 * Approach: Keep track of the minimum price seen so far and the maximum profit that can be obtained.
 * Time: O(n)   Space: O(1)
 * Alt: Dynamic Programming -> O(n) time, O(n) space, mutates input.
 */

class Solution {
    public int BestTimeToBuyAndSellStock(int[] prices) {
        int minPrice = prices[0];
        int maxProfit = 0;
        for(int price:prices){
            if(price < minPrice){
                minPrice = price;
            }
            else if(price - minPrice > maxProfit){
                maxProfit = price - minPrice;
            }
        }
        return maxProfit;
    }
}