/*
 * LeetCode #74 - Search a 2D Matrix
 * https://leetcode.com/problems/search-a-2d-matrix/
 * Pattern: binary search
 * Approach: Treat the 2D matrix as a 1D array and perform binary search.
 * Time: O(log(m * n))   Space: O(1)
 * Alt: Linear search -> O(m * n) time, O(1) space.
 */

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int lo = 0;
        int hi = rows * cols - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int ele = matrix[mid/cols][mid%cols];

            if (ele == target) {
                return true;
            } else if (ele > target) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        } 
        return false;
    }
}