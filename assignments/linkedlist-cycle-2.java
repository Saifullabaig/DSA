/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
/**
 * Problem: Linked List Cycle II (https://leetcode.com/problems/linked-list-cycle-ii/)
 * Approach: Floyd's algorithm. Once slow and fast meet inside the cycle, the distance from the head
 *           to the cycle entry equals the distance from the meeting point to the entry, so moving
 *           entry (from head) and slow one step at a time makes them meet at the entry.
 * Time: O(n)  Space: O(1)
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head == null || head.next == null){
            return null;
        }
        ListNode fast = head;
        ListNode slow = head;
        ListNode entry = head;
        while(fast.next!= null && fast.next.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(slow == fast){
                while(slow!=entry){
                    slow = slow.next;
                    entry = entry.next;
                }
                return entry;
            }
        }
        return null;
    }
}
// https://leetcode.com/problems/linked-list-cycle-ii/