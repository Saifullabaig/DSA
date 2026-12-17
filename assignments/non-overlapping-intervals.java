/**
 * Problem: Non-overlapping Intervals (https://leetcode.com/problems/non-overlapping-intervals/)
 * Approach: Greedy interval scheduling: sort by end time and keep an interval whenever it starts at
 *           or after the end of the last kept one. Choosing the earliest end leaves the most room;
 *           the answer is n minus the number kept.
 * Time: O(n log n)  Space: O(1) extra (sorting aside)
 */
class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1], b[1]));
        int count = 1;
        int n = intervals.length;
        int end = intervals[0][1];
        for(int i = 1;i<n;i++){
            if(intervals[i][0]>=end){
                end = intervals[i][1];
                count++;
            }
        }
        return n-count;
    }
}
//https://leetcode.com/problems/non-overlapping-intervals/