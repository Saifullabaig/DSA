/**
 * Problem: Intersection of Multiple Arrays
 *          (https://leetcode.com/problems/intersection-of-multiple-arrays/)
 * Approach: Each array has distinct values in 1..1000, so count occurrences in a frequency array; a
 *           value is in every array exactly when its count equals the number of arrays. Scanning
 *           1..1000 gives sorted output.
 * Time: O(total elements + 1000)  Space: O(1000)
 */
class Solution {
    public List<Integer> intersection(int[][] nums) {
        int freq[] = new int[1001];
        int len = nums.length;

        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums[i].length;j++){
                freq[nums[i][j]]++;
            }
        }
        List<Integer> res = new ArrayList<>();
        for(int i=1;i<1001; i++){
            if(freq[i] == len) res.add(i);
        }
        return res;
    }
}
//https://leetcode.com/problems/intersection-of-multiple-arrays/