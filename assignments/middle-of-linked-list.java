/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
/**
 * Problem: Middle of the Linked List (https://leetcode.com/problems/middle-of-the-linked-list/)
 * Approach: Slow/fast pointers: fast moves two steps per slow step. When fast is at the last node
 *           (odd length) slow is the middle; when fast is at the second-to-last node (even length)
 *           slow.next is the second middle, which the problem asks for.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null){
            if(fast.next != null){
                if(fast.next.next != null){
                    fast = fast.next.next;
                }else{
                    return slow.next;
                }
            }else{
                return slow;
            }
            slow =slow.next;
        }
        return slow;
    }
}
//https://leetcode.com/problems/middle-of-the-linked-list/