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
 * Problem: Linked List Cycle (https://leetcode.com/problems/linked-list-cycle/)
 * Approach: Floyd's tortoise and hare: slow moves one step and fast two. If there is a cycle they
 *           must meet; if fast reaches the end there is none.
 * Time: O(n)  Space: O(1)
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head == null || head.next == null){
            return false;
        }
        ListNode fast = head;
        ListNode slow = head;
        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }
}
//https://leetcode.com/problems/linked-list-cycle/