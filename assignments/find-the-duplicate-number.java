/**
 * Problem: Find the Duplicate Number (https://leetcode.com/problems/find-the-duplicate-number/)
 * Approach: Floyd's cycle detection on the implicit linked list i -> nums[i]. Because some value is
 *           pointed to twice, the list has a cycle whose entry is the duplicate. Phase 1 finds a
 *           meeting point of slow and fast pointers; phase 2 restarts one pointer from the
 *           beginning and moves both one step at a time until they meet at the cycle entry.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int findDuplicate(int[] nums) {
        int fast = nums[0];
        int slow = nums[0];
        do {
            fast = nums[nums[fast]];
            slow = nums[slow];
        }while(fast != slow);
        
        // Phase 2: distance from start to cycle entry equals distance from meeting point to entry
        fast = nums[0];
        while(fast!=slow){
            fast = nums[fast];
            slow = nums[slow];
        }
        return slow;
    }
}
//https://leetcode.com/problems/find-the-duplicate-number/