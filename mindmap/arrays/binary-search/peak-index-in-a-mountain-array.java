/**
 * Problem: Peak Index in a Mountain Array
 *          (https://leetcode.com/problems/peak-index-in-a-mountain-array/)
 * Approach: Binary search on the slope. If arr[mid] < arr[mid + 1] we are on the rising side, so
 *           the peak is to the right; otherwise mid is on the falling side or is the peak, so keep
 *           it (end = mid). The loop ends when start == end at the peak.
 * Time: O(log n)  Space: O(1)
 */
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int start = 0, end = arr.length-1, mid;
        while(start<end){
            mid = (start+end)/2;
            if(arr[mid]<arr[mid+1]){
                start=mid+1;
            }else{
                end=mid;
            }
        }
        return start;
    }
}
//https://leetcode.com/problems/peak-index-in-a-mountain-array/