/**
 * Problem: Number of Flowers in Full Bloom
 *          (https://leetcode.com/problems/number-of-flowers-in-full-bloom/)
 * Approach: Sort start times and end times separately. For a person arriving at t, the number of
 *           flowers blooming is (flowers started at or before t) - (flowers ended strictly before
 *           t), found with an upper-bound and a lower-bound binary search.
 * Time: O((n + p) log n)  Space: O(n)
 */
class Solution {
    public int[] fullBloomFlowers(int[][] flowers, int[] people) {
        int n = flowers.length;
        int[] start = new int[n];
        int[] end = new int[n];
        
        for (int i = 0; i < n; i++) {
            start[i] = flowers[i][0];
            end[i] = flowers[i][1];
        }
        
        Arrays.sort(start);
        Arrays.sort(end);
        
        int[] res = new int[people.length];
        
        for (int i = 0; i < people.length; i++) {
            int t = people[i];
            int started = binarySearchUpperBound(start, t);
            int ended = binarySearchLowerBound(end, t);
            res[i] = started - ended;
        }
        
        return res;
    }
    
    private int binarySearchUpperBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        return left;
    }
    
    private int binarySearchLowerBound(int[] arr, int target) {
        int left = 0;
        int right = arr.length;
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        return left;      
    }
}
//https://leetcode.com/problems/number-of-flowers-in-full-bloom/