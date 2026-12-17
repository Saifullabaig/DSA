/**
 * Problem: Check If N and Its Double Exist
 *          (https://leetcode.com/problems/check-if-n-and-its-double-exist/)
 * Approach: Single pass with a hash map of values seen so far. For each num, check whether its
 *           double, or (when num is even) its half, was already seen; this catches the pair
 *           whichever element comes first. (Despite the folder name, this solution uses hashing
 *           rather than binary search.)
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public boolean checkIfExist(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : arr){
            if(map.containsKey(2*num) || num%2 == 0 && map.containsKey(num/2)) return true;
            map.put(num, 0);
        }
        return false;
    }
}
//https://leetcode.com/problems/check-if-n-and-its-double-exist/