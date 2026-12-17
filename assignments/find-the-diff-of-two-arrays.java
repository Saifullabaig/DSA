/**
 * Problem: Find the Difference of Two Arrays
 *          (https://leetcode.com/problems/find-the-difference-of-two-arrays/)
 * Approach: Put each array into a HashSet (removing duplicates), then collect the values of set1
 *           missing from set2 and vice versa.
 * Time: O(n + m)  Space: O(n + m)
 */
class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();
        for (int num : nums1){
            set1.add(num);
        }
        for (int num : nums2){
            set2.add(num);
        }
        List<Integer> diff1 = new ArrayList<>();
        List<Integer> diff2 = new ArrayList<>();
        for (int num : set1){
            if (!set2.contains(num)){
                diff1.add(num);
            }
        }
        for (int num : set2) {
            if (!set1.contains(num)){
                diff2.add(num);
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        res.add(diff1);
        res.add(diff2);
        return res;
    }
}
//https://leetcode.com/problems/find-the-difference-of-two-arrays/