/**
 * Problem: Merge Sorted Array (https://leetcode.com/problems/merge-sorted-array/)
 * Approach: Fill nums1 from the back with three pointers: compare the last unmerged elements of
 *           both arrays and put the larger at position i. Writing from the end never overwrites
 *           unread data; once nums2 is used up, the rest of nums1 is already in place.
 * Time: O(m + n)  Space: O(1)
 */
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m-1;
        int p2 = n-1;
        int i = m+n-1;
        while(p2>=0){
            if(p1 >= 0 && nums1[p1] >= nums2[p2]){
                nums1[i--] = nums1[p1--];
            }else{
                nums1[i--] = nums2[p2--];
            } 
        }
    }
}
//https://leetcode.com/problems/merge-sorted-array/