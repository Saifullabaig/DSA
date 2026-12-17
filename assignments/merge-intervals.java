/**
 * Problem: Merge Intervals (https://leetcode.com/problems/merge-intervals/)
 * Approach: Sort by start time. Keep a current [start, end]; an interval that starts at or before
 *           end overlaps and extends end, otherwise the current interval is finished and a new one
 *           begins.
 * Time: O(n log n)  Space: O(n)
 */
class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        if(intervals.length == 0 || intervals == null){
            return res.toArray(new int[0][]);
        }
        Arrays.sort(intervals, (a,b)-> a[0]-b[0]);
        int start = intervals[0][0];
        int end = intervals[0][1];
        for(int[] arr: intervals){
            if(arr[0] <= end){
                end = Math.max(end, arr[1]);
            }else{
                res.add(new int[]{start, end});
                start = arr[0];
                end = arr[1];
            }
        }
        res.add(new int[]{start, end});
        return res.toArray(new int[0][]);
    }
}
//https://leetcode.com/problems/merge-intervals/